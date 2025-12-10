public class Conditionals {
    public static void main(String[] args) {
        Conditionals MagicEightBall = new Conditionals();

    }//main method

    public Conditionals(){

        //make a question String and print it
        String question = "Will I do well on my midterms?";
        System.out.println(question);

        //random number 0–10
        int randomInt = (int)(Math.random() * 11);

        //conditional responses
        if(randomInt == 0){
            System.out.println("Absolutely, yes");
        }
        else if(randomInt == 1){
            System.out.println("Hmm... not too sure");
        }
        else if(randomInt == 2){
            System.out.println("Nope.");
        }
        else if(randomInt == 3){
            System.out.println("Heck no");
        }
        else if(randomInt == 4){
            System.out.println("Maybe?");
        }
        else if(randomInt == 5){
            System.out.println("Better not tell you now...");
        }
        else if(randomInt == 6){
            System.out.println("Yes!");
        }
        else if(randomInt == 7){
            System.out.println("Very doubtful.");
        }
        else if(randomInt == 8){
            System.out.println("In the near future");
        }
        else if(randomInt == 9){
            System.out.println("Not yet");
        }
        else {
            System.out.println("Of course");
        }

    }//constructor method
}
