import javax.swing.*;      // Library untuk membuat GUI
import java.awt.*;         // Library untuk mengatur layout

public class LoginScreen {

    public static void main(String[] args) {

        // ==========================================
        // Membuat JFrame (Jendela Utama)
        // ==========================================
        JFrame frame = new JFrame("Sistem Login Rahasia");
        frame.setSize(350, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        // ==========================================
        // Membuat JPanel dengan GridLayout
        // 3 Baris dan 2 Kolom
        // ==========================================
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 2));

        // ==========================================
        // Membuat Komponen GUI
        // ==========================================
        JLabel lblUsername = new JLabel("Username:");
        JTextField txtUsername = new JTextField();

        JLabel lblPassword = new JLabel("Password:");
        JTextField txtPassword = new JTextField();

        JLabel lblKosong = new JLabel("");

        JButton btnLogin = new JButton("Login");

        // ==========================================
        // Menambahkan Komponen ke Panel
        // ==========================================
        panel.add(lblUsername);
        panel.add(txtUsername);

        panel.add(lblPassword);
        panel.add(txtPassword);

        panel.add(lblKosong);
        panel.add(btnLogin);

        // Menambahkan panel ke JFrame
        frame.add(panel);

        // ==========================================
        // Event Listener menggunakan Lambda
        // ==========================================
        btnLogin.addActionListener(e -> {

            // Mengambil input username dan password
            String username = txtUsername.getText();
            String password = txtPassword.getText();

            // =====================================================
            // LOGIKA IF-ELSE
            // Jika username yang dimasukkan adalah "admin"
            // DAN password yang dimasukkan adalah "12345",
            // maka sistem akan menampilkan pesan Login Berhasil.
            // =====================================================
            if (username.equals("admin") && password.equals("12345")) {

                JOptionPane.showMessageDialog(
                        frame,
                        "Login Berhasil! Selamat Datang!"
                );

            }

            // =====================================================
            // Jika username atau password tidak sesuai,
            // maka sistem akan menampilkan pesan Login Gagal.
            // =====================================================
            else {

                JOptionPane.showMessageDialog(
                        frame,
                        "Login Gagal! Periksa kembali data Anda!"
                );

            }

        });

        // ==========================================
        // Menampilkan JFrame ke layar
        // ==========================================
        frame.setVisible(true);

    }
}
