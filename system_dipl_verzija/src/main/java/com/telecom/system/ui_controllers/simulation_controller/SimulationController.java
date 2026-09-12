package com.telecom.system.ui_controllers.simulation_controller;



import com.telecom.system.Charging.ChargingService;
import com.telecom.system.Mediation.dto.CdrDTO;
import com.telecom.system.Mediation.dto.DataDto;
import com.telecom.system.Mediation.dto.SmsDto;
import com.telecom.system.Mediation.service.MediationService;
import com.telecom.system.repo.MediationRepo.SubscriberRepo;


import com.telecom.system.services.InvoiceService.InvoiceService;
import com.telecom.system.services.PdfInvoiceService.PdfInvoiceService;
import javafx.application.Platform;
import javafx.concurrent.Task;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

import org.springframework.stereotype.Component;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;


@Component
public class SimulationController {

    private final SubscriberRepo subscriberRepo;
    private final MediationService mediationService;
    private final ChargingService chargingService;
    private final InvoiceService invoiceService;
    private final PdfInvoiceService pdfInvoiceService;

    @FXML
    private Button startButton;

    @FXML
    private Label generisanjeLabel;

    @FXML
    private Label medijacijaLabel;

    @FXML
    private Label chargingLabel;

    @FXML
    private Label billingLabel;


    public SimulationController(
            SubscriberRepo subscriberRepo,
            MediationService mediationService,
            ChargingService chargingService,
            InvoiceService invoiceService,
            PdfInvoiceService pdfInvoiceService
    ) {
        this.subscriberRepo = subscriberRepo;
        this.mediationService = mediationService;
        this.chargingService = chargingService;
        this.invoiceService = invoiceService;
        this.pdfInvoiceService = pdfInvoiceService;
    }


    @FXML
    public void initialize() {

        startButton.setOnAction(event -> startSimulation());

    }

    // #################### START SIMULACIJE ########################################3
    private void startSimulation() {

        startButton.setDisable(true);

        Task<Void> simulationTask = new Task<>() {

            @Override
            protected Void call() throws Exception {

                // ############## 1. GENERISANJE ####################

                runGeneration();

                Platform.runLater(() ->
                        generisanjeLabel.setStyle(
                                "-fx-background-color: #22c55e;"
                        )
                );

                Thread.sleep(1000);



                // ################## 2. MEDIJACIJA #######################

                runMediation();

                Platform.runLater(() ->
                        medijacijaLabel.setStyle(
                                "-fx-background-color: #22c55e;"
                        )
                );

                Thread.sleep(1000);



                // ################## 3. CHARGING ###################


                runCharging();

                Platform.runLater(() ->
                        chargingLabel.setStyle(
                                "-fx-background-color: #22c55e;"
                        )
                );

                Thread.sleep(1000);



                // ######################### 4. BILLING #################################


                runBilling();

                Platform.runLater(() ->
                        billingLabel.setStyle(
                                "-fx-background-color: #22c55e;"
                        )
                );

                Thread.sleep(1000);



                Platform.runLater(() -> showSuccessPopup());

                return null;
            }
        };



        simulationTask.setOnSucceeded(event -> {

            startButton.setDisable(false);

            System.out.println("================================");
            System.out.println("SIMULACIJA ZAVRŠENA");
            System.out.println("================================");

        });




        simulationTask.setOnFailed(event -> {

            startButton.setDisable(false);

            Throwable exception = simulationTask.getException();

            if (exception != null) {
                exception.printStackTrace();

                Platform.runLater(() -> showErrorPopup(exception));
            }

        });




        Thread thread = new Thread(
                simulationTask,
                "telecom-simulation-thread"
        );

        thread.setDaemon(true);

        thread.start();
    }




    private void runGeneration()
            throws IOException, InterruptedException {

        System.out.println("GENERISANJE...");

        ProcessBuilder processBuilder =
                new ProcessBuilder(
                        "make",
                        "run"
                );


        processBuilder.directory(
                new File(
                        "/home/boskotomicevic/Desktop/Telecom-Charging-System-Simulator-master/c-simulator"
                )
        );


        processBuilder.inheritIO();


        Process process =
                processBuilder.start();


        int exitCode =
                process.waitFor();


        if (exitCode != 0) {

            throw new RuntimeException(
                    "Generisanje nije uspelo. Exit code: "
                            + exitCode
            );
        }


        System.out.println("GENERISANJE ZAVRŠENO");
    }


    private void runMediation()
            throws IOException {

        System.out.println("MEDIJACIJA...");


        List<CdrDTO> cdrList =
                mediationService.binaryToCdrDTO();


        List<SmsDto> smsList =
                mediationService.binaryToSmsDto();


        List<DataDto> dataList =
                mediationService.binaryToDataDto();


        System.out.println(
                "CDR: " + cdrList.size()
        );


        System.out.println(
                "SMS: " + smsList.size()
        );


        System.out.println(
                "DATA: " + dataList.size()
        );


        System.out.println(
                "MEDIJACIJA ZAVRŠENA"
        );
    }




    private void runCharging()
            throws Exception {

        System.out.println("CHARGING...");


        List<CdrDTO> cdrList =
                mediationService.binaryToCdrDTO();


        List<SmsDto> smsList =
                mediationService.binaryToSmsDto();


        List<DataDto> dataList =
                mediationService.binaryToDataDto();


        chargingService.calculateCallCost(
                cdrList
        );


        chargingService.calculateSmsCost(
                smsList
        );


        chargingService.calculateDataCost(
                dataList
        );


        System.out.println(
                "CHARGING ZAVRŠEN"
        );
    }




    private void runBilling()
            throws Exception {

        System.out.println("BILLING...");


        List<String> msisdns =
                subscriberRepo.findAllMsisdn();


        System.out.println(
                "Broj korisnika: "
                        + msisdns.size()
        );


        for (String msisdn : msisdns) {

            System.out.println(
                    "Generisanje invoice-a za: "
                            + msisdn
            );


            var invoice =
                    invoiceService
                            .totalInvoiceForCertainMsisdn(
                                    msisdn
                            );


            byte[] pdfBytes =
                    pdfInvoiceService
                            .generateInvoicePdf(
                                    invoice
                            );


            String filename =
                    msisdn + "-invoice.pdf";


            Path outputPath =
                    Paths.get(filename);


            Files.write(
                    outputPath,
                    pdfBytes
            );


            System.out.println(
                    "PDF napravljen: "
                            + outputPath.toAbsolutePath()
            );
        }


        System.out.println(
                "BILLING ZAVRŠEN"
        );
    }




    private void showSuccessPopup() {

        Alert alert =
                new Alert(
                        Alert.AlertType.INFORMATION
                );


        alert.setTitle(
                "Simulacija zavrsena"
        );


        alert.setHeaderText(
                "Simulacija je uspesno zavrsena!"
        );


        alert.setContentText(
                "Svi racuni su uspesno generisani.\n\n"
                        + "Racune možete pogledati u tabu "
                        + "„Korisnici“."
        );


        alert.showAndWait();
    }




    private void showErrorPopup(
            Throwable exception
    ) {

        Alert alert =
                new Alert(
                        Alert.AlertType.ERROR
                );


        alert.setTitle(
                "Greska"
        );


        alert.setHeaderText(
                "Simulacija nije uspesno zavrsena."
        );


        alert.setContentText(
                "Doslo je do greske tokom izvrsavanja simulacije.\n\n"
                        + exception.getMessage()
        );


        alert.showAndWait();
    }
}