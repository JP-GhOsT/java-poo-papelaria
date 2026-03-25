package Material;

public class Caderno extends Material_Escolar{
	private int numeroFolhas;
	private String tipoCapa;
	private int materiasCaderno;
	
	
	Caderno() 
	{super();}
	
	Caderno(double preço, int quantidade, int numeroFolhas, String tipocapa, int materiasCaderno){
		super(preço, quantidade);
		this.numeroFolhas = numeroFolhas;
		this.tipoCapa = tipocapa;
		this.materiasCaderno = materiasCaderno;
	}

	public int getNumeroFolhas() {
		return numeroFolhas;
	}

	public void setNumeroFolhas(int numeroFolhas) {
		this.numeroFolhas = numeroFolhas;
	}

	public String getTipocapa() {
		return tipoCapa;
	}

	public void setTipocapa(String tipocapa) {
		this.tipoCapa = tipocapa;
	}

	public int getMateriasCaderno() {
		return materiasCaderno;
	}

	public void setMateriasCaderno(int materiasCaderno) {
		this.materiasCaderno = materiasCaderno;
	}
	
	
}
