package act2.beans;

public class Empleado {
	private String dni;
	private String nombre;
	private String apellidos;
	private String email;
	private String genero;
	
	
	public Empleado(String dni, String nombre, String apellidos, String email, String genero) {
		super();
		this.dni = dni;
		this.nombre = nombre;
		this.apellidos = apellidos;
		this.email = email;
		this.genero = genero;
	}
	
	public String nombreCompleto() {
		return this.nombre + " " + this.apellidos;
	}
	
	public String literalGenero() {
		if (this.genero.equalsIgnoreCase("H")) {
			return "Hombre";
		}else if (this.genero.equalsIgnoreCase("M")) {
			return "Mujer";
		}else {
			return "Desconcido";
		}
	}

	public String getDni() {
		return dni;
	}

	public void setDni(String dni) {
		this.dni = dni;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellidos() {
		return apellidos;
	}

	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getGenero() {
		return genero;
	}

	public void setGenero(String genero) {
		this.genero = genero;
	}
	
	
	
	
	
	
} // Fin de clase
