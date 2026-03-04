package org.example;

import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;
import com.openai.models.chat.completions.ChatCompletion;
import com.openai.models.chat.completions.ChatCompletionCreateParams;

import java.util.Scanner;

        public class Main {
            public static void main(String[] args) {
                OpenAIClient client = OpenAIOkHttpClient.builder()
                        .baseUrl("https://openrouter.ai/api/v1")
                        .apiKey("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")
                        .build();


                Scanner scanner = new Scanner(System.in);
                String mensaje;
                String salida;
                while (true) {
                    System.out.print(">>> ");
                    mensaje =  scanner.nextLine();
                    if (mensaje.equalsIgnoreCase("exit")) {
                        System.exit(0);
                    }
                    ChatCompletion completion = client.chat().completions().create(
                            ChatCompletionCreateParams.builder()
                                    .model("stepfun/step-3.5-flash:free")
                                    .addUserMessage("Eres un agente de interfaz natural de una aplicación para gestionar alumnos." +
                                            "La base de datos tiene una tabla alumnos: id (serial), nombre(varchar), curso(varchar), ciclo(varchar), nota(decimal)." +
                                            "Vas a recibir un mensaje del usuario y deberas decidir si lo que solicita se puede realizar realizando una consulta sql." +
                                            "si es que no, deberás dar una respuesta adecuada a lo que pide. si se puede realizar, devuelve exactamente la consulta" +
                                            "sql que habria que ejecutar. Esta es la peticion:"+mensaje)
                                    .build()
                    );
                    System.out.println("<<< " +completion.choices().get(0).message().content());
                }
            }



        }
