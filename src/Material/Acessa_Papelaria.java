package Material;
import javax.swing.JOptionPane;


public class Acessa_Papelaria {
	public static void main(String [] args) {
		
		//primeira acesso ao método construtor padrão de Papelaria
		Papelaria a = new Papelaria();
		a.setCaderno("brochura");
		System.out.println("caderno tipo: " + a.getCaderno());
		
		Papelaria b = new Papelaria("lápis de cor");
		System.out.println("lápis tipo: " + b.get_lapis() + "\n");
		
		//segundo acesso do método consrutor padrão da Papelaria
		Material_Escolar c = new Material_Escolar();
		
		/*terceiro acesso ao método construtor padrão da Papelaria
		 * provocado autómaticante por causa da herança*/	
		Caderno e = new Caderno();
		int folhas = Integer.parseInt(JOptionPane.showInputDialog("Digite o numero de folhas: "));
		
		String capa = JOptionPane.showInputDialog("Digite o tipo de capa: ");
		
		int materias = Integer.parseInt(JOptionPane.showInputDialog("Digite a quantidade de materias do caderno: "));
		
		double preço = Double.parseDouble(JOptionPane.showInputDialog("Digite o preço do caderno: "));
		
		int quantidade = Integer.parseInt(JOptionPane.showInputDialog("Digite a quantidade de caixas lapis: "));
	
		e.setNumeroFolhas(folhas);
		e.setTipocapa(capa);
		e.setMateriasCaderno(materias);
		e.setPreçoCaderno(preço);
		e.setQuantidadeCaixa(quantidade);
		
		System.out.println("Numero de folhas do caderno: " + e.getNumeroFolhas() + "\n");
		System.out.println("Tipo de capa do caderno: " + e.getTipocapa() + "\n");
		System.out.println("Numero de materias do caderno: " + e.getMateriasCaderno() + "\n");
		System.out.println("Preço do caderno: " + e.get_preço_caderno() + "\n");
		System.out.println("Quantidade de caixas de lapis: " + e.get_quantidade_caixas_lapis() + "\n");
	}
}
