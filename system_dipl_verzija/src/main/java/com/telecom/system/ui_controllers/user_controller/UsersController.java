package com.telecom.system.ui_controllers.user_controller;

import com.telecom.system.repo.MediationRepo.SubscriberRepo;
import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

@Component
public class UsersController {

    private final SubscriberRepo subscriberRepo;

    @FXML
    private TableView<String> invoiceTable;

    @FXML
    private TableColumn<String, String> typeColumn;

    @FXML
    private TableColumn<String, Void> descriptionColumn;

    public UsersController(SubscriberRepo subscriberRepo) {
        this.subscriberRepo = subscriberRepo;
    }


    public void openInvoiceForMsisdn(String msisdn) throws IOException {


        String filename = msisdn + "-invoice.pdf";

        try {
            Path path = Paths.get(filename).toAbsolutePath();

            System.out.println("Otvaram: " + path);

            new ProcessBuilder(
                    "xdg-open",
                    path.toString()
            ).start();

        } catch (IOException e) {
            e.printStackTrace();
        }

    }


    @FXML
    public void initialize() {

        typeColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue())
        );

        descriptionColumn.setCellFactory(column ->
                new TableCell<String, Void>() {

                    private final Button button = new Button("Otvori");

                    {
                        button.setOnAction(event -> {
                            String msisdn = getTableView()
                                    .getItems()
                                    .get(getIndex());

                            System.out.println("Kliknut korisnik: " + msisdn);



                            try {
                                openInvoiceForMsisdn(msisdn);
                            } catch (IOException e) {
                                throw new RuntimeException(e);
                            }

                        });
                    }

                    @Override
                    protected void updateItem(Void item, boolean empty) {
                        super.updateItem(item, empty);

                        setGraphic(empty ? null : button);
                    }
                }
        );

        List<String> msisdns = subscriberRepo.findAllMsisdn();

        invoiceTable.getItems().setAll(msisdns);
    }
}