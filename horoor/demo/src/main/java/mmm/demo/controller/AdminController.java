package mmm.demo.controller;

import mmm.demo.model.User;
import mmm.demo.model.WalletTransaction;
import mmm.demo.service.UserService;
import mmm.demo.exception.UserException;
import mmm.demo.service.WalletTransactionServiceAdmin;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private UserService userService;

    @Autowired
    private WalletTransactionServiceAdmin walletTransactionService;

    @GetMapping("/users")
    public ResponseEntity<List<User>> getAllUsers(@RequestHeader("Authorization") String jwt) throws UserException {
        User admin = userService.findUserProfileByJwt(jwt);

        if (!admin.getRole().equals("ROLE_ADMIN")) {
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }

        List<User> users = userService.getAllUsers();

        users.forEach(u -> u.setPassword(null));

        return new ResponseEntity<>(users, HttpStatus.OK);
    }

    @GetMapping("/wallet-transactions")
    public ResponseEntity<List<WalletTransaction>> getAllWalletTransactions(@RequestHeader("Authorization") String jwt) throws UserException {
        User admin = userService.findUserProfileByJwt(jwt);

        if (!admin.getRole().equals("ROLE_ADMIN")) {
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }

        List<WalletTransaction> transactions = walletTransactionService.getAllTransactions();
        return new ResponseEntity<>(transactions, HttpStatus.OK);
    }
}
