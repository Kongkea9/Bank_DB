package controller;

import model.Account;
import model.dto.TransactionRequest;
import model.service.AccountService;
import view.AccountView;

public class AccountController {

    private final AccountView view;
    private final AccountService service;

    public AccountController(AccountView view, AccountService service) {
        this.view = view;
        this.service = service;
    }

    public void createAccount(){
        Account newAccount = view.showAccountCreation();
        service.createAccount(newAccount);
    }

    public void findAccountById(){
        try{
            Integer id = view.showEnterId();
            view.showAccountDetail(
                    service.getRepository(id)
            );
        }catch (NullPointerException e){
            System.out.println(e.getMessage());

        }
    }

    public void transferMoney(){
        TransactionRequest request = view.showTransactionRequest();
        service.transferMoney(request);
    }

    public void showAllTransactions(){
        view.ShowTransactionRecord(
                service.getAllTransactions()
        );
    }
}
