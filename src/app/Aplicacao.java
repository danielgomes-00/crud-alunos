package app;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.SystemColor;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;

import dao.DaoUsuario;
import modelo.Usuario;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JOptionPane;
import javax.swing.ImageIcon;

public class Aplicacao extends JFrame {
    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField txt_nome;
    private JTextField txt_email;
    private JTextField txt_idade;

    private Usuario aluno;
    private DaoUsuario dao;
    private List<Usuario> listaAlunos;
    private DefaultTableModel tableModel;
    private JTable tabela_aluno;
    private int idRef;

    private JButton btn_gravar;
    private JButton btn_cancelar;
    private JButton btn_excluir;
    private JButton btn_pesquisar;

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    Aplicacao frame = new Aplicacao();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /**
     * Create the frame.
     */
    public Aplicacao() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 714, 482);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(new BorderLayout(0, 0));
        setContentPane(contentPane);
        inicializarComponentes();
    }

    private void inicializarComponentes() {
        aluno = new Usuario();
        dao = new DaoUsuario();
        tableModel = new DefaultTableModel();

        idRef = 0;

        JScrollPane scrollPane = new JScrollPane();
        contentPane.add(scrollPane, BorderLayout.CENTER);

        JPanel panel = new JPanel();
        scrollPane.setViewportView(panel);
        panel.setLayout(null);

        JLabel lblNewLabel = new JLabel("Sistema de Gerenciamento de Alunos");
        lblNewLabel.setForeground(SystemColor.textHighlight);
        lblNewLabel.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 20));
        lblNewLabel.setBounds(136, 11, 400, 33);
        panel.add(lblNewLabel);

        JLabel lblNewLabel_1 = new JLabel("Nome:");
        lblNewLabel_1.setBackground(new Color(240, 240, 240));
        lblNewLabel_1.setForeground(new Color(0, 0, 0));
        lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblNewLabel_1.setBounds(48, 59, 77, 25);
        panel.add(lblNewLabel_1);

        JLabel lblNewLabel_1_1 = new JLabel("Email:");
        lblNewLabel_1_1.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblNewLabel_1_1.setBounds(48, 119, 77, 25);
        panel.add(lblNewLabel_1_1);

        JLabel lblNewLabel_1_1_1 = new JLabel("Idade:");
        lblNewLabel_1_1_1.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblNewLabel_1_1_1.setBounds(430, 119, 77, 25);
        panel.add(lblNewLabel_1_1_1);

        txt_nome = new JTextField();
        txt_nome.setBounds(50, 88, 472, 20);
        panel.add(txt_nome);
        txt_nome.setColumns(10);

        txt_email = new JTextField();
        txt_email.setBounds(48, 155, 339, 20);
        panel.add(txt_email);
        txt_email.setColumns(10);

        txt_idade = new JTextField();
        txt_idade.setBounds(421, 155, 101, 20);
        panel.add(txt_idade);
        txt_idade.setColumns(10);

        btn_gravar = new JButton("Gravar / Atualizar");
        btn_gravar.setIcon(new ImageIcon(Aplicacao.class.getResource("/resources/editar.png")));
        btn_gravar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (validateFields()) {
                    gravar();
                    limpaCampos();
                    atualizarTabela();
                }
            }

            private void gravar() {
                aluno.setNome(txt_nome.getText());
                aluno.setEmail(txt_email.getText());
                aluno.setIdade(Integer.parseInt(txt_idade.getText()));

                if (idRef == 0) {
                    dao.inserirAluno(aluno);
                    JOptionPane.showMessageDialog(null, "Aluno inserido com sucesso!");
                } else {
                    aluno.setId(idRef);
                    dao.atualizarAluno(aluno);
                    JOptionPane.showMessageDialog(null, "Aluno atualizado com sucesso!");
                }
            }
        });
        btn_gravar.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 14));
        btn_gravar.setBounds(34, 201, 192, 33);
        panel.add(btn_gravar);

        btn_cancelar = new JButton("Cancelar");
        btn_cancelar.setIcon(new ImageIcon(Aplicacao.class.getResource("/resources/cancelar.png")));
        btn_cancelar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                limpaCampos();
            }
        });
        btn_cancelar.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 14));
        btn_cancelar.setBounds(263, 201, 124, 33);
        panel.add(btn_cancelar);

        btn_excluir = new JButton("Excluir");
        btn_excluir.setIcon(new ImageIcon(Aplicacao.class.getResource("/resources/excluir.png")));
        btn_excluir.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (idRef != 0) {
                    excluir();
                    limpaCampos();
                    atualizarTabela();
                }
            }

            private void excluir() {
                dao.deletarAluno(idRef);
                JOptionPane.showMessageDialog(null, "Aluno excluído com sucesso!");
            }
        });
        btn_excluir.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 14));
        btn_excluir.setBounds(424, 201, 112, 33);
        panel.add(btn_excluir);

        btn_pesquisar = new JButton(" Pesquisar");
        btn_pesquisar.setIcon(new ImageIcon(Aplicacao.class.getResource("/resources/lupa.png")));
        btn_pesquisar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                pesquisa(txt_nome.getText());
            }

            private void pesquisa(String nome) {
                listaAlunos = dao.getPesquisarPorNome(nome);
                montaTabela();
            }
        });
        btn_pesquisar.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 14));
        btn_pesquisar.setBounds(532, 80, 144, 33);
        panel.add(btn_pesquisar);

        JScrollPane scrollPane_1 = new JScrollPane();
        scrollPane_1.setBounds(34, 255, 623, 143);
        panel.add(scrollPane_1);

        tabela_aluno = new JTable();
        tabela_aluno.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                carregaInformacoes();
            }

            private void carregaInformacoes() {
                String nome;
                String email;
                String idade;
           
                int linha = tabela_aluno.getSelectedRow();

                nome = tabela_aluno.getValueAt(linha, 1).toString();
                email = tabela_aluno.getValueAt(linha, 2).toString();
                idade = tabela_aluno.getValueAt(linha, 3).toString();

                idRef = (int) tabela_aluno.getValueAt(linha, 0);

                txt_nome.setText(nome);
                txt_email.setText(email);
                txt_idade.setText(idade);

                toggleButtons();
            }
        });
        scrollPane_1.setViewportView(tabela_aluno);
        
        JLabel lblNewLabel_2 = new JLabel("* Preencha todos os campos obrigatórios para as operações serem ativadas");
        lblNewLabel_2.setForeground(Color.RED);
        lblNewLabel_2.setBounds(224, 417, 452, 14);
        panel.add(lblNewLabel_2);

        criaModeloTabela();
        atualizarTabela();
        addDocumentListeners();
        toggleButtons();
    }

    private void criaModeloTabela() {
        tableModel.addColumn("ID");
        tableModel.addColumn("Nome");
        tableModel.addColumn("E-Mail");
        tableModel.addColumn("Idade");

        tabela_aluno.setModel(tableModel);
    }

    private void limpaCampos() {
        txt_nome.setText("");
        txt_email.setText("");
        txt_idade.setText("");

        idRef = 0;

        tabela_aluno.clearSelection();
        toggleButtons();
    }

    private void atualizarTabela() {
        listaAlunos = dao.getUsuarios();
        montaTabela();
    }

    private void montaTabela() {
        tableModel.setNumRows(0);
        Object[] coluna = new Object[4];
        for (Usuario alunoTMP : listaAlunos) {
            coluna[0] = alunoTMP.getId();
            coluna[1] = alunoTMP.getNome();
            coluna[2] = alunoTMP.getEmail();
            coluna[3] = alunoTMP.getIdade();
            tableModel.addRow(coluna);
        }
    }

    private void addDocumentListeners() {
        DocumentListener docListener = new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
                toggleButtons();
            }

            public void removeUpdate(DocumentEvent e) {
                toggleButtons();
            }

            public void changedUpdate(DocumentEvent e) {
                toggleButtons();
            }
        };

        txt_nome.getDocument().addDocumentListener(docListener);
        txt_email.getDocument().addDocumentListener(docListener);
        txt_idade.getDocument().addDocumentListener(docListener);
    }

    private void toggleButtons() {
        boolean isAnyFieldEmpty = txt_nome.getText().isEmpty() || txt_email.getText().isEmpty() || txt_idade.getText().isEmpty();
        btn_gravar.setEnabled(!isAnyFieldEmpty);
        btn_cancelar.setEnabled(!isAnyFieldEmpty);
        btn_excluir.setEnabled(idRef != 0);
    }

    private boolean validateFields() {
        String nome = txt_nome.getText();
        String email = txt_email.getText();
        String idadeStr = txt_idade.getText();

        if (nome.isEmpty()) {
            showErrorDialog("O campo nome é obrigatório.");
            return false;
        }

        if (email.isEmpty()) {
            showErrorDialog("O campo email é obrigatório.");
            return false;
        }

        if (idadeStr.isEmpty()) {
            showErrorDialog("O campo idade é obrigatório.");
            return false;
        }

        try {
            Integer.parseInt(idadeStr);
        } catch (NumberFormatException e) {
            showErrorDialog("O campo idade deve ser um número inteiro.");
            return false;
        }

        return true;
    }

    private void showErrorDialog(String message) {
        JOptionPane.showMessageDialog(this, message, "Erro de Validação", JOptionPane.ERROR_MESSAGE);
    }
}
