package com.api.crud2.client;

import com.api.crud2.product.Product;
import com.api.crud2.product.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping(path = "/client")
public class ClientController {
    @Autowired
    private ClientRepository clientRepository;

    @Autowired
    private ProductRepository productRepository;

    @GetMapping(path = "/all")
    public @ResponseBody Iterable<Client> getAll(){
        return clientRepository.findAll();
    }

    @GetMapping(path = "/{id}")
    public @ResponseBody Optional<Client> getClient(@PathVariable int id){
        return clientRepository.findById(id);
    }

    @PostMapping(path = "/add")
    public @ResponseBody String addClient(@RequestParam String name){
        Client newClient = new Client();
        newClient.setName(name);
        newClient.setProducts(new ArrayList<Product>());
        clientRepository.save(newClient);
        return "Cliente registrado com sucesso!";
    }

    @DeleteMapping(path = "/{id}")
    public @ResponseBody String delClient(@PathVariable int id){
        clientRepository.deleteById(id);
        return "Cliente excluído com sucesso!";
    }

    @PutMapping(path = "/{id}")
    public @ResponseBody Optional<Client> updateClient(@PathVariable int id, @RequestBody String name){
        Optional<Client> client = clientRepository.findById(id);
        Optional<Client> updatedClient;
        client.ifPresent((client1) -> {
            client1.setName(name);
            clientRepository.save(client1);
        });
        return clientRepository.findById(id);
    }

    @PutMapping(path = "/{id}/addProduct")
    public @ResponseBody String addClientProduct(@PathVariable int id, @RequestBody AddProductRequestBody body){
        Optional<Client> client = clientRepository.findById(id);
        Optional<Product> product = productRepository.findById(body.productId);
        client.ifPresent(client1 -> {
            product.ifPresent(product1 -> {
                List<Product> newListOfProducts = client1.getProducts();
                newListOfProducts.add(product1);
                client1.setProducts(newListOfProducts);
                clientRepository.save(client1);
            });
        });
        return "Produto adicionado à lista do cliente com sucesso!";
    }

    @PutMapping(path = "/{id}/removeProduct")
    public @ResponseBody String removeClientProduct(@PathVariable int id, @RequestBody RemoveProductBody body){
        Optional<Client> client = clientRepository.findById(id);
        client.ifPresent(client1 -> {
            List<Product> newListOfProducts = client1.getProducts();
            newListOfProducts.remove(body.productIndex);
            client1.setProducts(newListOfProducts);
            clientRepository.save(client1);
        });
        return "Produto removido da lista do cliente com sucesso!";
    }
}
