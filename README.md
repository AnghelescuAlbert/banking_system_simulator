# My implementation
### Users
I begin with generating the users with the builder design pattern.
Each user contains: firstName, lastName, a list of accounts, and a list of transactions
where I keep track of the transactions for the printTransactions command.
### Accounts
Each account contains: a list of cards, a list of transactions (I need a list of transactions
for each account because when calling the "report" command we need a way to access the transactions
of each account), paymentHistory for the "spendingsReport" command where I need to keep track
only for the online payments. The Account class is abstract because I don't want to initialize
the class, but initialize a ClassicAccount or a SavingsAccount.
I am generating the Account objects with a factory design pattern.
### Commands
I am using the command and factory design patterns for the command parsing like this:
In the input we receive the type of the command (printUsers, payOnline etc.) and based on this 
we build the required class and then execute the command. Each command class implemented the Command
interface, encapsulating the logic specified to that operation.

### Transactions
Similar to the commands workflow, I used the factory design pattern to modularize each transaction
type.
