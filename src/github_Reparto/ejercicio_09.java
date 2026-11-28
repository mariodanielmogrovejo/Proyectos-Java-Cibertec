package github_Reparto;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JTextArea;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class ejercicio_09 extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JLabel lblPrecio;
	private JTextField txtPrecio;
	private JButton btnBorrar;
	private JButton btnProcesar;
	private JTextArea txtS;
	private JLabel lblCantidad;
	private JTextField txtCantidad;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ejercicio_09 frame = new ejercicio_09();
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
	public ejercicio_09() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		lblPrecio = new JLabel("Precio");
		lblPrecio.setBounds(10, 8, 99, 10);
		contentPane.add(lblPrecio);
		
		txtPrecio = new JTextField();
		txtPrecio.setColumns(10);
		txtPrecio.setBounds(119, 5, 76, 16);
		contentPane.add(txtPrecio);
		
		btnBorrar = new JButton("Borrar");
		btnBorrar.addActionListener(this);
		btnBorrar.setBounds(339, 26, 76, 18);
		contentPane.add(btnBorrar);
		
		btnProcesar = new JButton("Procesar");
		btnProcesar.addActionListener(this);
		btnProcesar.setBounds(339, 0, 76, 18);
		contentPane.add(btnProcesar);
		
		txtS = new JTextArea();
		txtS.setBounds(10, 54, 421, 199);
		contentPane.add(txtS);
		
		lblCantidad = new JLabel("Cantidad");
		lblCantidad.setBounds(10, 31, 99, 10);
		contentPane.add(lblCantidad);
		
		txtCantidad = new JTextField();
		txtCantidad.setColumns(10);
		txtCantidad.setBounds(119, 28, 76, 16);
		contentPane.add(txtCantidad);

	}

	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnBorrar) {
			actionPerformedBtnBorrar(e);
		}
		if (e.getSource() == btnProcesar) {
			actionPerformedBtnProcesar(e);
		}
	}
	protected void actionPerformedBtnProcesar(ActionEvent e) {
		
		
		
	Double precio, IC, IDT, IV, ID1, ID2;
	int unidades;
	
	precio = Double.parseDouble(txtPrecio.getText()); 
	unidades = Integer.parseInt(txtCantidad.getText());
	
	IC = precio * unidades;
	ID1 = 0.10 * IC;
	ID2 = 0.10 * (IC - ID1);
	IDT = ID1 + ID2;
	IV = IC - IDT;
	
	txtS.setText("----IMPORTES-----\n\n");
	txtS.append("IMPORTE DE COMPRA:\t\t" + IC + "\n");		
	txtS.append("IMPPORTE DE DESCUENTO TOTAL:\t\t" + IDT + "\n");
	txtS.append("IMPORTE DE VENTA:\t\t" + IV + "\n");	
		
		
		
	}
	protected void actionPerformedBtnBorrar(ActionEvent e) {
		
		txtCantidad.setText("");
		txtPrecio.setText("");
		txtS.setText("");
		
		
		
		
		
		
		
		
	}
}
