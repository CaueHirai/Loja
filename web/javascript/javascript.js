function buscarCEP() {
                let cep = document.getElementById("cep").value;

                // Remove caracteres não numéricos
                cep = cep.replace(/\D/g, '');

                fetch("https://viacep.com.br/ws/" + cep + "/json/")
                        .then(response => {
                            if (!response.ok) {
                                throw new Error("Erro na requisição");
                            }
                            return response.json();
                        })
                        .then(data => {
                            // Verifica se o CEP existe
                            if (data.erro) {
                                alert("CEP não encontrado!");
                                document.getElementById("rua").value="";
                            } else
                            {
                                document.getElementById("rua").value = data.logradouro;
                                document.getElementById("bairro").value = data.bairro;
                                document.getElementById("cidade").value = data.localidade;
                                document.getElementById("uf").value = data.uf;
                            }
                        })
                        .catch(error => {
                            alert("Erro: " + error.message);
                        });
            }