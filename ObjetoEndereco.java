

	public class ObjetoEndereco {
	    
	    public static void main(String[] args) {
	        
	        Estado sp = new Estado("São Paulo", "SP");
	        
	        Cidade saoCarlos = new Cidade("hb", sp);
	        
	        Endereco endereco = new Endereco("Rua das Flores", 123, "Centro", "13560-000", saoCarlos);
	        
	        System.out.println(" ENDEREÇO COMPLETO ");
	        System.out.println(endereco);
	        
	        System.out.println(" Seus Dados");
	        System.out.println("Rua: " + endereco.getRua());
	        System.out.println("Número: " + endereco.getNumero());
	        System.out.println("Cidade: " + endereco.getCidade().getNome());
	        System.out.println("Estado: " + endereco.getCidade().getEstado().getNome());
	    }
	}
