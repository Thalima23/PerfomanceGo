package salao.controller;

	import java.util.ArrayList;
	import java.util.List;
	import salao.model.Servico;
	import salao.repository.ServicoRepository;

	public class ServicoController implements ServicoRepository {
		
		 private List<Servico> listaServicos = new ArrayList<>();

		@Override
		public void criarServico(Servico servico) {
			// TODO Auto-generated method stub
			listaServicos.add(servico);
	        System.out.println("Serviço adicionado com sucesso!");
	    }
		

		 @Override
		    public void listarTodos() {
		        if (listaServicos.isEmpty()) {
		            System.out.println("Nenhum serviço cadastrado.");
		            return;
		        }
		        for (Servico s : listaServicos) {
		            s.exibirDetalhes();
		        }
		    }
		 
		 @Override
		    public void consultarPorId(int id) {
		        Servico servico = buscarPorId(id);
		        if (servico != null) {
		            servico.exibirDetalhes();
		        } else {
		            System.out.println("Serviço não encontrado!");
		        }
		    }

		    @Override
		    public void atualizarServico(Servico servico) {
		        Servico existente = buscarPorId(servico.getId());
		        if (existente != null) {
		            listaServicos.set(listaServicos.indexOf(existente), servico);
		            System.out.println("Serviço atualizado!");
		        } else {
		            System.out.println("Serviço não encontrado para atualização!");
		        }
		    }

		    @Override
		    public void deletarServico(int id) {
		        Servico servico = buscarPorId(id);
		        if (servico != null) {
		            listaServicos.remove(servico);
		            System.out.println("Serviço removido!");
		        } else {
		            System.out.println("Serviço não encontrado para exclusão!");
		        }
		    }

		    // Método auxiliar
		    public Servico buscarPorId(int id) {
		        for (Servico s : listaServicos) {
		            if (s.getId() == id) {
		                return s;
		            }
		        }
		        return null;
		    }
		}