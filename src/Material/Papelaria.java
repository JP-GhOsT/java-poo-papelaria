package Material;

public class Papelaria {
	private String caderno;
	private String lapis;
	Papelaria()
	{System.out.println("acesso ao método construtor padrão da superclasse Papelaria");}
	
	Papelaria (String lapis){
		this.lapis = lapis;
	}

	public String getCaderno() {
		return caderno;
	}

	public void setCaderno(String caderno) {
		this.caderno = caderno;
	}
	
	public String get_lapis() {
		return lapis;
	}
}
