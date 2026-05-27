void main(String[]args) {


    int[] numeros = {1,2,7,9,4,6};

    int maior=0;
    int menor= numeros.length;
    for (int i=0; i<numeros.length; i++) {


        if (numeros[i] >maior) {
            maior = numeros[i];
        }if  (numeros[i] < menor) {
            menor = numeros[i];
        }


        }

    IO.println(menor);
    IO.println(maior);

    }
