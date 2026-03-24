class PabellonCirujia {
    private int numero;
    private String especialidad;
    private Estado estado;

    public PabellonCirujia(int numero, String especialidad, Estado estado){
        this.numero = numero;
        this.especialidad = especialidad;
        this.estado = estado;
    }
    public int getNumero() {
        return numero;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "DemoPabellonCirujia{" +
                "especialidad='" + especialidad + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    void main() {
        
    }
}