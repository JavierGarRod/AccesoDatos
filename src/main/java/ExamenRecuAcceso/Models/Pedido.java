package ExamenRecuAcceso.Models;

import java.util.Objects;

public class Pedido {
	private int id;
	private Producto prodructo;
	private int cajas;
	private double precioCaja;
	private EstadoPedido estado;
	private String cliete;
	private Alumno vendedor;
	
	
	//CONSTRUCTOR
	public Pedido(int id, Producto prodructo, int cajas, double precioCaja, EstadoPedido estado, String cliete,
			Alumno vendedor) {
		super();
		this.id = id;
		this.prodructo = prodructo;
		this.cajas = cajas;
		this.precioCaja = precioCaja;
		this.estado = estado;
		this.cliete = cliete;
		this.vendedor = vendedor;
	}

	public Pedido() {
		super();
	}
	

	//GETTERS AND SETTERS
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public Producto getProdructo() {
		return prodructo;
	}

	public void setProdructo(Producto prodructo) {
		this.prodructo = prodructo;
	}

	public int getCajas() {
		return cajas;
	}
	
	public void setCajas(int cajas) {
		this.cajas = cajas;
	}

	public double getPrecioCaja() {
		return precioCaja;
	}

	public void setPrecioCaja(double precioCaja) {
		this.precioCaja = precioCaja;
	}

	public EstadoPedido getEstado() {
		return estado;
	}

	public void setEstado(EstadoPedido estado) {
		this.estado = estado;
	}

	public String getCliete() {
		return cliete;
	}

	public void setCliete(String cliete) {
		this.cliete = cliete;
	}

	public Alumno getVendedor() {
		return vendedor;
	}

	public void setVendedor(Alumno vendedor) {
		this.vendedor = vendedor;
	}

	
	//MÉTODOS
	public double getImporte() {
		return this.cajas*this.precioCaja;
	}

	//EQUALS Y HASHCODE
	@Override
	public int hashCode() {
		return Objects.hash(Integer.valueOf(id));
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Pedido other = (Pedido) obj;
		return id == other.id;
	}


	//TOSTRING
	@Override
	public String toString() {
		return "Pedido [id=" + id + ", cajas=" + cajas + ", precioCaja=" + precioCaja + ", cliete=" + cliete + "]";
	}
}
