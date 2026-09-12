import java.util.Scanner;

public class BankApplication {
    
    
    private static final Scanner scanner = new Scanner(System.in);
    private static String loggedInUser = null;

    public static void main(String[] args) {
        System.out.println("=== Çınar Bank Sistemine Hoş Geldiniz ===");

        if (!login()) {
            System.out.println("Hatalı kullanıcı adı veya şifre! Sistem kapatılıyor.");
            scanner.close();
            return;
        }

        boolean isRunning = true;
       
        while (isRunning) {
            printMainMenu();
            int secim = getIntInput();

           
            switch (secim) {
                case 1 -> handleCalculator();
                case 2 -> handleCurrencyExchange();
                case 3 -> handleTransfer();
                case 4 -> handleApplications();
                case 5 -> handleQROperations();
                case 6 -> {
                    System.out.println("Çıkış yapılıyor... İyi günler dileriz, " + loggedInUser + "!");
                    isRunning = false;
                }
                default -> System.out.println("Geçersiz bir değer girdiniz, lütfen tekrar deneyin.");
            }
        }
        
        scanner.close(); 
    }

   

    private static boolean login() {
        String correctUsername = "Murat";
        String correctPassword = "123123";

        System.out.print("Kullanıcı Adı: ");
        String username = scanner.nextLine();

        System.out.print("Şifre: ");
        String password = scanner.nextLine();

        if (username.equals(correctUsername) && password.equals(correctPassword)) {
            loggedInUser = username;
            System.out.println("\nGiriş başarılı! Hoş geldiniz, " + loggedInUser + ".");
            return true;
        }
        return false;
    }

    private static void printMainMenu() {
        System.out.println("\n--- ANA MENÜ ---");
        System.out.println("1: Hesap Makinesi");
        System.out.println("2: Döviz Hesaplama");
        System.out.println("3: Para Transferi");
        System.out.println("4: Başvurular");
        System.out.println("5: QR İşlemler");
        System.out.println("6: Çıkış");
        System.out.print(loggedInUser + ", hangi işlemi yapmak istersin?: ");
    }

 

    private static void handleCalculator() {
        System.out.print("İşlem seç (1: +, 2: -, 3: *, 4: /): ");
        int choice = getIntInput();

        switch (choice) {
            case 1 -> {
                System.out.print("Kaç sayıyı toplamak istiyorsun?: ");
                int count = getIntInput();
                double sum = 0;
                for (int i = 1; i <= count; i++) {
                    System.out.print(i + ". Sayı: ");
                    sum += scanner.nextDouble();
                }
                System.out.println("Sonuç: " + sum);
            }
            case 2 -> {
                System.out.print("Birinci sayı: ");
                double num1 = scanner.nextDouble();
                System.out.print("İkinci sayı: ");
                double num2 = scanner.nextDouble();
                System.out.println("Sonuç: " + (num1 - num2));
            }
            case 3 -> {
                System.out.print("Kaç sayıyı çarpmak istiyorsun?: ");
                int count = getIntInput();
                double total = 1;
                for (int i = 1; i <= count; i++) {
                    System.out.print(i + ". Sayı: ");
                    total *= scanner.nextDouble();
                }
                System.out.println("Sonuç: " + total);
            }
            case 4 -> {
                System.out.print("Bölünen sayı: ");
                double num1 = scanner.nextDouble();
                System.out.print("Bölen sayı: ");
                double num2 = scanner.nextDouble();
                if (num2 == 0) {
                    System.out.println("Hata: Bir sayı sıfıra bölünemez!");
                } else {
                    System.out.println("Sonuç: " + (num1 / num2));
                }
            }
            default -> System.out.println("Geçersiz işlem tipi.");
        }
    }

    private static void handleCurrencyExchange() {
        final double DOLAR_KURU = 35.40;
        final double EURO_KURU = 36.27;
        final double ALTIN_KURU = 3050.0;

        System.out.print("Döviz Tipi Seç (1: Dolar, 2: Euro, 3: Altın): ");
        int currencyId = getIntInput();

        System.out.print("Dönüştürmek istediğin miktar (TL): ");
        double tlAmount = scanner.nextDouble();

        switch (currencyId) {
            case 1 -> System.out.printf("%.2f TL = %.2f Dolar\n", tlAmount, (tlAmount / DOLAR_KURU));
            case 2 -> System.out.printf("%.2f TL = %.2f Euro\n", tlAmount, (tlAmount / EURO_KURU));
            case 3 -> System.out.printf("%.2f TL = %.2f Gram Altın\n", tlAmount, (tlAmount / ALTIN_KURU));
            default -> System.out.println("Geçersiz döviz seçimi.");
        }
    }

    private static void handleTransfer() {
        System.out.println("Örnek ID: MRT21");
        System.out.print("Alıcı ID: ");
        String targetId = scanner.nextLine(); 

        System.out.print("Gönderilecek Tutar (TL): ");
        double amount = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("Açıklama: ");
        String description = scanner.nextLine();

        System.out.println("\n=== İŞLEM ÖZETİ ===");
        System.out.println("Alıcı ID: " + targetId);
        System.out.println("Tutar: " + amount + " TL");
        System.out.println("Açıklama: " + description);
        System.out.println("Durum: BAŞARILI");
    }

    private static void handleApplications() {
        System.out.println("=== Başvurular ===");
        System.out.println("1: Kredi Kartı Başvurusu\n2: Banka Kartı Başvurusu");
        System.out.print("Seçim: ");
        int card = getIntInput();

        if (card == 1 || card == 2) {
            String cardType = (card == 1) ? "Kredi Kartı" : "Banka Kartı";
            System.out.print("Teslimat Adresi Giriniz: ");
            String address = scanner.nextLine();
            
            System.out.println("\n=== İŞLEM ÖZETİ ===");
            System.out.println("Başvuru: " + cardType);
            System.out.println("Adresiniz: " + address);
            System.out.println("Durum: Kartınız en kısa sürede adresinize teslim edilecektir!");
        } else {
            System.out.println("Geçersiz kart seçimi.");
        }
    }

    private static void handleQROperations() {
        System.out.println("== QR İşlemler ==");
        System.out.println("Not: Konum servislerinizin aktif olduğundan emin olun.");
        System.out.println("1: Para Çekme \n2: Para Yatırma \n3: Ödeme Yapma");
        System.out.print("Seçim: ");
        int qr = getIntInput();

        switch (qr) {
            case 1 -> {
                System.out.print("Çekilecek Miktar (TL): ");
                int amount = getIntInput();
                System.out.println(amount + " TL QR ile çekme işleminiz onaylandı. Lütfen ATM'den paranızı alın.");
            }
            case 2 -> {
                System.out.print("Yatırılacak Miktar (TL): ");
                int amount = getIntInput();
                System.out.println(amount + " TL hesabınıza aktarıldı.");
            }
            case 3 -> System.out.println("Lütfen kameranızı sanal POS üzerindeki QR koda doğru tutun...");
            default -> System.out.println("Geçersiz işlem.");
        }
    }


    private static int getIntInput() {
        while (!scanner.hasNextInt()) {
            System.out.print("Lütfen geçerli bir sayı girin: ");
            scanner.next();
        }
        int value = scanner.nextInt();
        scanner.nextLine(); 
        return value;
    }
}
