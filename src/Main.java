import com.mysql.cj.xdevapi.PreparableStatement;

import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;


void main() {
    JFrame tela = new JFrame("Cadastro para Adoção");
    tela.setSize(600,600);
    tela.setLayout(null);

    JLabel labelNome = new JLabel("Nome");
    labelNome.setBounds(20,30,150,40);
    tela.add(labelNome);

    JTextField textNome = new JTextField();
    textNome.setBounds(20,60,150,40);
    tela.add(textNome);

    JLabel labelIdade = new JLabel("idade");
    labelIdade.setBounds(20,100,150,40);
    tela.add(labelIdade);

    JTextField textIdade = new JTextField();
    textIdade.setBounds(20,130,140,40);
    tela.add(textIdade);

    JComboBox textTipo = new JComboBox(TipoAnimal.values());
    textTipo.setBounds(20,180,150,40);
    tela.add(textTipo);


    JLabel labelRaca = new JLabel("Raca");
    labelRaca.setBounds(20,210,150,40);
    tela.add(labelRaca);

    JTextField textRaca = new JTextField();
    textRaca.setBounds(20,250 ,150,40);
    tela.add(textRaca);

    JLabel labelEndereco = new JLabel("Endereco");
    labelEndereco.setBounds(20,290,150,40);
    tela.add(labelEndereco);

    JTextField textEndereco = new JTextField();
    textEndereco.setBounds(20,320,150,40);
    tela.add(textEndereco);

    JLabel labelTelefone = new JLabel("Telefone");
    labelTelefone.setBounds(20,350,150,40);
    tela.add(labelTelefone);

    JTextField textTelefone = new JTextField();
    textTelefone.setBounds(20,380,150,40);
    tela.add(textTelefone);


    JButton enviar = new JButton("Enviar");
    enviar.setBounds(80,450,150,40);
    tela.add(enviar);


    enviar.addActionListener(e -> {
                String nome = textNome.getText();
                String idade = textIdade.getText();
                String tipo1 = textTipo.getSelectedItem().toString();
                String raca = textRaca.getText();
                String endereco = textEndereco.getText();
                String telefone = textTelefone.getText();
                String sql = "INSERT INTO pets (nome, idade, tipo, raca, endereco, telefone) VALUES(?,?,?,?,?,?)";
                try {
                    // conexão com o banco
                    Connection conexao = Conexao.conectar();
                    PreparedStatement ps = conexao.prepareStatement(sql);
                    ps.setString(1, nome);
                    ps.setString(2, idade);
                    ps.setString(3, tipo1);
                    ps.setString(4, raca);
                    ps.setString(5, endereco);
                    ps.setString(6, telefone);


                    ps.executeUpdate();

                    JOptionPane.showMessageDialog(null, "Usuario salvo com sucesso");
                    ps.close();
                    ;

                } catch (Exception ex) {
                    throw new RuntimeException(ex);
                }
            });
        tela.setVisible(true);
    }