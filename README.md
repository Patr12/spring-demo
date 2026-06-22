demo
│
├── src/main/java/com/example/demo
│
│   ├── DemoApplication.java
│
│
│   ├── controller
│   │
│   │      ├── AuthController.java
│   │      ├── HomeController.java
│   │      ├── CustomerController.java
│   │      ├── AccountController.java
│   │      ├── TransactionController.java
│   │      └── LoanController.java
│   │
│
│   ├── model
│   │
│   │      ├── User.java
│   │      ├── Customer.java
│   │      ├── Account.java
│   │      ├── Transaction.java
│   │      └── Loan.java
│   │
│
│   ├── repository
│   │
│   │      ├── UserRepository.java
│   │      ├── CustomerRepository.java
│   │      ├── AccountRepository.java
│   │      ├── TransactionRepository.java
│   │      └── LoanRepository.java
│   │
│
│   ├── service
│   │
│   │      ├── UserService.java
│   │      ├── CustomerService.java
│   │      ├── AccountService.java
│   │      ├── TransactionService.java
│   │      └── LoanService.java
│   │
│
│   └── dto
│          │
│          ├── LoginRequest.java
│          ├── RegisterRequest.java
│          │
│          ├── CustomerRequest.java
│          ├── AccountRequest.java
│          ├── DepositRequest.java
│          ├── WithdrawRequest.java
│          └── LoanRequest.java
│
│
└── src/main/resources
       │
       ├── application.properties
       │
       ├── templates
       │      │
       │      ├── login.html
       │      ├── register.html
       │      ├── home.html
       │      ├── customers.html
       │      ├── accounts.html
       │      ├── loans.html
       │      └── transactions.html
       │
       └── static
              │
              ├── css
              └── js
