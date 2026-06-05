import java.util.HashSet;
import java.util.Set;

public class EmailUnico {

    public static int numUniqueEmails(String[] emails) {
        // Utilizamos HashSet porque ele automaticamente ignora valores duplicados
        Set<String> emailsUnicos = new HashSet<>();

        for (String email : emails) {
            // 1. Divide o e-mail em duas partes: nome local e domínio
            String[] partes = email.split("@");
            String nomeLocal = partes[0];
            String dominio = partes[1];

            // 2. Regra do '+': se houver um '+', cortamos a string e pegamos só o que vem antes dele
            if (nomeLocal.contains("+")) {
                nomeLocal = nomeLocal.substring(0, nomeLocal.indexOf('+'));
            }

            // 3. Regra do '.': removemos todos os pontos do nome local
            nomeLocal = nomeLocal.replace(".", "");

            // 4. Juntamos o e-mail limpo e adicionamos ao HashSet
            String emailLimpo = nomeLocal + "@" + dominio;
            emailsUnicos.add(emailLimpo);
        }

        // O tamanho do HashSet será a quantidade de e-mails únicos
        return emailsUnicos.size();
    }

    public static void main(String[] args) {
        System.out.println("--- Teste Atividade 008 (LeetCode: Unique Email Addresses) ---\n");
        
        // Exemplo 1 da atividade
        String[] emails1 = {
            "test.email+alex@leetcode.com",
            "test.e.mail+bob.cathy@leetcode.com",
            "testemail+david@lee.tcode.com"
        };
        int resultado1 = numUniqueEmails(emails1);
        System.out.println("Exemplo 1 - Entrada: [\"test.email+alex@leetcode.com\", \"test.e.mail+bob.cathy@leetcode.com\", \"testemail+david@lee.tcode.com\"]");
        System.out.println("Exemplo 1 - Saída: " + resultado1 + " (Esperado: 2)\n");

        // Exemplo 2 da atividade
        String[] emails2 = {
            "a@leetcode.com",
            "b@leetcode.com",
            "c@leetcode.com"
        };
        int resultado2 = numUniqueEmails(emails2);
        System.out.println("Exemplo 2 - Entrada: [\"a@leetcode.com\", \"b@leetcode.com\", \"c@leetcode.com\"]");
        System.out.println("Exemplo 2 - Saída: " + resultado2 + " (Esperado: 3)\n");
    }
}