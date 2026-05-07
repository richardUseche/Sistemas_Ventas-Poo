package entidades;

/**
 *
 * @author RichardAndresUsecheL
 */
public class Articulo {
    
    private int id;
    private int categoria;
    private String categoriaNombre;
    private String codigo;
    private String nombre;
    private double precioVenta;
    private int stock;
    private String imagen;
    private String descripcion;
    private boolean activo;

    public Articulo() {
    }

    public Articulo(int id,
            int categoria, 
            String categoriaNombre, 
            String codigo, 
            String nombre, 
            double precioVenta, 
            int stock,
            String imagen,
            String descripcion, 
            boolean activo) {
        this.id = id;
        this.categoria = categoria;
        this.categoriaNombre = categoriaNombre;
        this.codigo = codigo;
        this.nombre = nombre;
        this.precioVenta = precioVenta;
        this.stock = stock;
        this.imagen = imagen;
        this.descripcion = descripcion;
        this.activo = activo;
    }

    public Articulo(int id, String codigo, String nombre, double precioVenta, int stock) {
        this.id = id;
        this.codigo = codigo;
        this.nombre = nombre;
        this.precioVenta = precioVenta;
        this.stock = stock;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCategoria() {
        return categoria;
    }

    public void setCategoria(int categoria) {
        this.categoria = categoria;
    }

    public String getCategoriaNombre() {
        return categoriaNombre;
    }

    public void setCategoriaNombre(String categoriaNombre) {
        this.categoriaNombre = categoriaNombre;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecioVenta() {
        return precioVenta;
    }

    public void setPrecioVenta(double precioVenta) {
        this.precioVenta = precioVenta;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public String getImagen() {
        return imagen;
    }

    public void setImagen(String imagen) {
        this.imagen = imagen;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    @Override
    public String toString() {
        return "Articulo{" + "id=" + id +
                ", categoria=" + categoria +
                ", categoriaNombre=" + categoriaNombre + 
                ", codigo=" + codigo + 
                ", nombre=" + nombre +
                ", precioVenta=" + precioVenta 
                + ", stock=" + stock + 
                ", imagen=" + imagen +
                ", descripcion=" + descripcion + 
                ", activo=" + activo + '}';
    }
    
    
    
    
}
