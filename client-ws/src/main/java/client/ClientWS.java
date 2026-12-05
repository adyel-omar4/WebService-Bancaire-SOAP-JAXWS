package client;

import proxy.BankAccount;
import proxy.EBank;
import proxy.EBankService;

import java.util.List;
public class ClientWS {
    public static void main(String[] args) {
        EBankService middleware =
                new EBank().getEBankServicePort();
        System.out.println(
                middleware.convertEuroToDH(54544)
        );
        BankAccount bankAccount = middleware.getAccount(1);
        System.out.println(bankAccount.getAccountId());
        System.out.println(bankAccount.getBalance());
        System.out.println(bankAccount.getCreatedAt());
        List<BankAccount> accountlist = middleware.accountlist();
        accountlist.forEach(acc -> {
            System.out.println("-----------------");
            System.out.println(acc.getAccountId());
            System.out.println(acc.getBalance());
            System.out.println(acc.getCreatedAt());
        });
    }
}
