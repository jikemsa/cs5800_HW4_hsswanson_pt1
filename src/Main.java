//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    IO.println("Homework 4");
    //note to self - bridge is orthogonal decoupling, mediator is orchestration. STOP WRITING MEDIATOR
    //mediator = network switch, bridge = hyperdimensional CNC rails
    EmailChannel emailChannel = new EmailChannel();
    SMSChannel smsChannel = new SMSChannel();
    PushChannel pushChannel = new PushChannel();
    User[] users = new User[9]; //figure out how to generate these with for loops another day?
    users[0]=new User(new CODPayment(emailChannel));
    users[1]=new User(new OnlinePayment(emailChannel));
    users[2]=new User(new BitcoinPayment(emailChannel));
    users[3]=new User(new CODPayment(smsChannel));
    users[4] = new User(new OnlinePayment(smsChannel));
    users[5] = new User(new BitcoinPayment(smsChannel));
    users[6] = new User(new CODPayment(pushChannel));
    users[7] = new User(new OnlinePayment((pushChannel)));
    users[8] = new User(new BitcoinPayment(pushChannel));
    for(User user:users){

        user.mayPayment();
    }

}
