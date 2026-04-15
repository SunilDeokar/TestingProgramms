package test;

public class repchar {
    // Online Java Compiler
// Use this editor to write, compile and run your Java code online

        public static void main(String[] args) {
            String input="saguaasss";


            for(int i=0; i<input.length();i++){
                int count=0;
                boolean alreadyCounted=false;
                for(int k=0; k<i;k++){
                    if(input.charAt(k)==input.charAt(i)){
                        alreadyCounted=true;
                        break;
                    }
                }

                if (alreadyCounted==true){
                    continue;
                }
                for (int j=0;j<input.length();j++){
                    if(input.charAt(j)==input.charAt(i)){
                        count++;
                    }

                }
                System.out.println(input.charAt(i)+"= "+ count);
                //System.out.println("abcd");


            }
        }
    }
