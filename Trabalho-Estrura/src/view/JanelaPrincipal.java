package view;

import controller.SistemaController;
import model.Pessoa;
import model.Usuario;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class JanelaPrincipal extends JFrame {

    private SistemaController controller;

    private JTextField txtUsuario;
    private JPasswordField txtSenha;

    private JTextArea txtAreaFila;

    private JTextField txtNome;
    private JTextField txtTelefone;
    private JTextField txtEmail;

    private JButton btnCadastrar;
    private JButton btnAtender;
    private JButton btnCadastrarUsuario;
    private JButton btnRemoverPessoa;
    private JButton btnVisualizarUsuarios;

    private final Color FUNDO = new Color(18, 18, 18);
    private final Color CARD = new Color(28, 28, 28);
    private final Color CARD_SECUNDARIO = new Color(35, 35, 35);

    private final Color VERDE = new Color(0, 255, 170);

    private final Color TEXTO = Color.WHITE;

    private final Color TEXTO_SECUNDARIO =
            new Color(170, 170, 170);

    public JanelaPrincipal() {

        controller = new SistemaController();

        setTitle("Central de Atendimento");

        setSize(1200, 700);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        getContentPane().setBackground(FUNDO);

        mostrarTelaLogin();
    }


    private void mostrarTelaLogin() {

        getContentPane().removeAll();

        JPanel fundo = new JPanel(new GridBagLayout());

        fundo.setBackground(FUNDO);

        JPanel card = new JPanel();

        card.setPreferredSize(new Dimension(420, 360));

        card.setBackground(CARD);

        card.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(50, 50, 50),
                                1
                        ),
                        new EmptyBorder(35, 35, 35, 35)
                )
        );

        card.setLayout(
                new BoxLayout(card, BoxLayout.Y_AXIS)
        );

        JLabel titulo =
                new JLabel("CENTRAL DE ATENDIMENTO");

        titulo.setFont(
                new Font("Segoe UI", Font.BOLD, 25)
        );

        titulo.setForeground(VERDE);

        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitulo =
                new JLabel("Sistema de gerenciamento");

        subtitulo.setForeground(TEXTO_SECUNDARIO);

        subtitulo.setFont(
                new Font("Segoe UI", Font.PLAIN, 14)
        );

        subtitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        txtUsuario = new JTextField();

        txtSenha = new JPasswordField();

        estilizarCampo(txtUsuario);

        estilizarCampo(txtSenha);

        JButton btnEntrar =
                new JButton("ENTRAR");

        estilizarBotao(btnEntrar);

        card.add(titulo);

        card.add(Box.createVerticalStrut(10));

        card.add(subtitulo);

        card.add(Box.createVerticalStrut(35));

        card.add(criarLabel("Usuário"));

        card.add(txtUsuario);

        card.add(Box.createVerticalStrut(15));

        card.add(criarLabel("Senha"));

        card.add(txtSenha);

        card.add(Box.createVerticalStrut(30));

        card.add(btnEntrar);

        fundo.add(card);

        add(fundo);

        btnEntrar.addActionListener(e -> {

            String user = txtUsuario.getText();

            String senha =
                    new String(txtSenha.getPassword());

            if (controller.tentarLogin(user, senha)) {

                mostrarPainelPrincipal();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Usuário ou senha incorretos!"
                );
            }
        });

        revalidate();

        repaint();
    }


    private void mostrarPainelPrincipal() {

        getContentPane().removeAll();

        setLayout(new BorderLayout());

        Usuario logado =
                controller.getUsuarioLogado();


        JPanel topo =
                new JPanel(new BorderLayout());

        topo.setBackground(CARD);

        topo.setBorder(
                new EmptyBorder(20, 25, 20, 25)
        );

        JLabel titulo =
                new JLabel("CENTRAL DE ATENDIMENTO");

        titulo.setForeground(VERDE);

        titulo.setFont(
                new Font("Segoe UI", Font.BOLD, 28)
        );

        String tipo =
                logado.ehAdministrador()
                        ? "Administrador"
                        : "Consultor";

        JLabel usuario =
                new JLabel(
                        "Usuário: "
                                + logado.getUsername()
                                + " | Perfil: "
                                + tipo
                );

        usuario.setForeground(TEXTO_SECUNDARIO);

        usuario.setFont(
                new Font("Segoe UI", Font.PLAIN, 15)
        );

        JPanel info = new JPanel();

        info.setOpaque(false);

        info.setLayout(
                new BoxLayout(
                        info,
                        BoxLayout.Y_AXIS
                )
        );

        info.add(titulo);

        info.add(Box.createVerticalStrut(5));

        info.add(usuario);

        JButton btnLogout =
                new JButton("SAIR");

        estilizarBotao(btnLogout);

        topo.add(info, BorderLayout.WEST);

        topo.add(btnLogout, BorderLayout.EAST);

        add(topo, BorderLayout.NORTH);


        JPanel centro =
                new JPanel(new BorderLayout());

        centro.setBackground(FUNDO);

        centro.setBorder(
                new EmptyBorder(20, 20, 20, 20)
        );

        JPanel cardFila =
                new JPanel(new BorderLayout());

        cardFila.setBackground(CARD);

        cardFila.setBorder(
                new EmptyBorder(20, 20, 20, 20)
        );

        JLabel lblFila =
                new JLabel("FILA DE ATENDIMENTO");

        lblFila.setForeground(VERDE);

        lblFila.setFont(
                new Font("Segoe UI", Font.BOLD, 22)
        );

        txtAreaFila = new JTextArea();

        txtAreaFila.setEditable(false);

        txtAreaFila.setBackground(CARD_SECUNDARIO);

        txtAreaFila.setForeground(TEXTO);

        txtAreaFila.setFont(
                new Font("Consolas", Font.PLAIN, 15)
        );

        txtAreaFila.setBorder(
                new EmptyBorder(20, 20, 20, 20)
        );

        JScrollPane scroll =
                new JScrollPane(txtAreaFila);

        scroll.setBorder(
                BorderFactory.createEmptyBorder()
        );

        scroll.getViewport().setBorder(null);

        scroll.setViewportBorder(null);

        scroll.getViewport().setBackground(
                CARD_SECUNDARIO
        );

        scroll.setBackground(CARD_SECUNDARIO);

        cardFila.add(lblFila, BorderLayout.NORTH);

        cardFila.add(scroll, BorderLayout.CENTER);

        atualizarExibicaoFila();

        centro.add(cardFila, BorderLayout.CENTER);

        add(centro, BorderLayout.CENTER);


        JPanel lateral = new JPanel();

        lateral.setPreferredSize(
                new Dimension(330, 0)
        );

        lateral.setBackground(CARD);

        lateral.setBorder(
                new EmptyBorder(20, 20, 20, 20)
        );

        lateral.setLayout(
                new BoxLayout(
                        lateral,
                        BoxLayout.Y_AXIS
                )
        );

        JLabel tituloLateral =
                new JLabel("GERENCIAMENTO");

        tituloLateral.setForeground(VERDE);

        tituloLateral.setFont(
                new Font("Segoe UI", Font.BOLD, 22)
        );

        lateral.add(tituloLateral);

        lateral.add(Box.createVerticalStrut(25));

        txtNome = new JTextField();

        txtTelefone = new JTextField();

        txtEmail = new JTextField();

        estilizarCampo(txtNome);

        estilizarCampo(txtTelefone);

        estilizarCampo(txtEmail);

        lateral.add(criarLabel("Nome"));

        lateral.add(txtNome);

        lateral.add(Box.createVerticalStrut(12));

        lateral.add(criarLabel("Telefone"));

        lateral.add(txtTelefone);

        lateral.add(Box.createVerticalStrut(12));

        lateral.add(criarLabel("E-mail"));

        lateral.add(txtEmail);

        lateral.add(Box.createVerticalStrut(25));

        btnCadastrar =
                new JButton("ADICIONAR À FILA");

        btnAtender =
                new JButton("ATENDER PRÓXIMO");

        btnCadastrarUsuario =
                new JButton("CADASTRAR USUÁRIO");

        btnRemoverPessoa =
                new JButton("REMOVER DA FILA");

        btnVisualizarUsuarios =
                new JButton("VISUALIZAR USUÁRIOS");

        estilizarBotao(btnCadastrar);

        estilizarBotao(btnAtender);

        estilizarBotao(btnCadastrarUsuario);

        estilizarBotao(btnRemoverPessoa);

        estilizarBotao(btnVisualizarUsuarios);

        lateral.add(btnCadastrar);

        lateral.add(Box.createVerticalStrut(10));

        lateral.add(btnAtender);

        lateral.add(Box.createVerticalStrut(10));

        lateral.add(btnRemoverPessoa);

        lateral.add(Box.createVerticalStrut(10));

        lateral.add(btnCadastrarUsuario);

        lateral.add(Box.createVerticalStrut(10));

        lateral.add(btnVisualizarUsuarios);

        add(lateral, BorderLayout.EAST);


        if (!logado.ehAdministrador()) {

            txtNome.setEnabled(false);

            txtTelefone.setEnabled(false);

            txtEmail.setEnabled(false);

            btnCadastrar.setEnabled(false);

            btnAtender.setEnabled(false);

            btnCadastrarUsuario.setEnabled(false);

            btnRemoverPessoa.setEnabled(false);
        }


        btnCadastrar.addActionListener(e -> {

            if (txtNome.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Digite um nome!"
                );

                return;
            }

            controller.cadastrarPessoaNaFila(
                    txtNome.getText(),
                    txtTelefone.getText(),
                    txtEmail.getText()
            );

            txtNome.setText("");

            txtTelefone.setText("");

            txtEmail.setText("");

            atualizarExibicaoFila();
        });

        btnAtender.addActionListener(e -> {

            Pessoa atendida =
                    controller.atenderProximo();

            if (atendida != null) {

                JOptionPane.showMessageDialog(
                        this,
                        "Pessoa atendida:\n\n"
                                + "ID: "
                                + atendida.getId()
                                + "\nNome: "
                                + atendida.getNome()
                                + "\nTelefone: "
                                + atendida.getTelefone()
                                + "\nE-mail: "
                                + atendida.getEmail()
                );

                atualizarExibicaoFila();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Fila vazia!"
                );
            }
        });

        btnRemoverPessoa.addActionListener(e -> {

            String texto =
                    JOptionPane.showInputDialog(
                            this,
                            "Digite o ID:"
                    );

            if (texto != null) {

                try {

                    int id =
                            Integer.parseInt(texto);

                    boolean removido =
                            controller.removerPessoaDaFila(id);

                    if (removido) {

                        JOptionPane.showMessageDialog(
                                this,
                                "Pessoa removida!"
                        );

                        atualizarExibicaoFila();

                    } else {

                        JOptionPane.showMessageDialog(
                                this,
                                "Pessoa não encontrada!"
                        );
                    }

                } catch (Exception ex) {

                    JOptionPane.showMessageDialog(
                            this,
                            "ID inválido!"
                    );
                }
            }
        });

        btnCadastrarUsuario.addActionListener(e -> {

            JTextField campoUser =
                    new JTextField();

            JTextField campoSenha =
                    new JTextField();

            String[] tipos = {
                    "Administrador",
                    "Consultor"
            };

            JComboBox<String> combo =
                    new JComboBox<>(tipos);

            JPanel painel =
                    new JPanel(new GridLayout(0,1));

            painel.add(new JLabel("Usuário"));

            painel.add(campoUser);

            painel.add(new JLabel("Senha"));

            painel.add(campoSenha);

            painel.add(new JLabel("Tipo"));

            painel.add(combo);

            int resultado =
                    JOptionPane.showConfirmDialog(
                            this,
                            painel,
                            "Cadastrar Usuário",
                            JOptionPane.OK_CANCEL_OPTION
                    );

            if (resultado ==
                    JOptionPane.OK_OPTION) {

                boolean admin =
                        combo.getSelectedItem()
                                .equals("Administrador");

                boolean sucesso =
                        controller.cadastrarUsuario(
                                campoUser.getText(),
                                campoSenha.getText(),
                                admin
                        );

                if (sucesso) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Usuário cadastrado!"
                    );
                }
            }
        });

        btnVisualizarUsuarios.addActionListener(e -> {

            JOptionPane.showMessageDialog(
                    this,
                    controller.visualizarUsuarios()
            );
        });

        btnLogout.addActionListener(e -> {

            controller.deslogar();

            mostrarTelaLogin();
        });

        revalidate();

        repaint();
    }


    private void atualizarExibicaoFila() {

        txtAreaFila.setText(
                controller.visualizarFila()
        );
    }



    private JLabel criarLabel(String texto) {

        JLabel label = new JLabel(texto);

        label.setForeground(TEXTO);

        label.setFont(
                new Font("Segoe UI", Font.BOLD, 14)
        );

        return label;
    }

    private void estilizarCampo(JTextField campo) {

        campo.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        42
                )
        );

        campo.setBackground(
                new Color(40, 40, 40)
        );

        campo.setForeground(TEXTO);

        campo.setCaretColor(VERDE);

        campo.setFont(
                new Font("Segoe UI", Font.PLAIN, 14)
        );

        campo.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(60, 60, 60),
                                1
                        ),
                        new EmptyBorder(10, 12, 10, 12)
                )
        );
    }

    private void estilizarBotao(JButton botao) {

        botao.setBackground(VERDE);

        botao.setForeground(Color.BLACK);

        botao.setFocusPainted(false);

        botao.setBorderPainted(false);

        botao.setFont(
                new Font("Segoe UI", Font.BOLD, 14)
        );

        botao.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        botao.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        45
                )
        );
    }

}