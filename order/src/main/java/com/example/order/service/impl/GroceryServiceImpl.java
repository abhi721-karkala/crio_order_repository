package com.example.order.service.impl;
import com.example.order.dto.request.CreateGroceryRequest;
import com.example.order.dto.request.UpdateGroceryRequest;
import com.example.order.dto.response.GenericResponse;
import com.example.order.dto.response.GroceryListResponse;
import com.example.order.dto.response.GroceryResponse;
import com.example.order.entitity.Grocery;
import com.example.order.repository.GroceryRepository;
import com.example.order.service.GroceryService;
import io.micrometer.common.util.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


@Service
public class GroceryServiceImpl implements GroceryService {

    private final GroceryRepository groceryRepository;

    public GroceryServiceImpl(GroceryRepository groceryRepository) {
        this.groceryRepository = groceryRepository;
    }

    @Override
    public ResponseEntity<GenericResponse> createGrocery(CreateGroceryRequest createGroceryRequest) {
        Optional<Grocery> customer= groceryRepository.findByName(createGroceryRequest.getName());
        if (customer.isPresent()) {
            GenericResponse genericResponse = new GenericResponse();
            genericResponse.setStatus(HttpStatus.CONFLICT.value());
            genericResponse.setMessage("Item already exists");
            return new ResponseEntity<>(genericResponse, HttpStatus.CONFLICT);
        }

        try {
            saveGrocery(createGroceryRequest);
            return new ResponseEntity<>(new GenericResponse(HttpStatus.CREATED.value(),"Item created successfully!!",null), HttpStatus.CREATED);
        }catch (Exception e){
            GenericResponse genericResponse = new GenericResponse();
            genericResponse.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.value());
            genericResponse.setMessage(e.getMessage());
            return new ResponseEntity<>(genericResponse, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Override
    public ResponseEntity<GenericResponse> getGrocery(Long groceryId) {

        Optional<Grocery> groceryDetails= groceryRepository.findById(groceryId);

        if(groceryDetails.isPresent()) {
            Grocery grocery=groceryDetails.get();

            if(grocery.getQuantity() > 0) {
                GroceryResponse groceryResponse = setGroceryResponse(groceryDetails.get());
                return new ResponseEntity<>(new GenericResponse(HttpStatus.OK.value(),null,groceryResponse), HttpStatus.OK);
            }
            return new ResponseEntity<>(new GenericResponse(HttpStatus.OK.value(),"Item is Currently Unavailable",null), HttpStatus.OK);
        }

        return new ResponseEntity<>(new GenericResponse(HttpStatus.NOT_FOUND.value(),"No Data Found",null), HttpStatus.NOT_FOUND);
    }

    @Override
    public ResponseEntity<GenericResponse> getGroceries() {
        List<Grocery> groceryDetails = groceryRepository.findAll();

        if (groceryDetails.isEmpty()) {
            return new ResponseEntity<>(
                    new GenericResponse(HttpStatus.NOT_FOUND.value(), "No Data Found", null),
                    HttpStatus.NOT_FOUND
            );
        }

        List<GroceryListResponse> groceryResponseList = new ArrayList<>();

        for (Grocery grocery : groceryDetails) {
            GroceryListResponse response = new GroceryListResponse();
            if(grocery.getQuantity() > 0) {
                BeanUtils.copyProperties(grocery, response);
                groceryResponseList.add(response);
            }
        }

        return new ResponseEntity<>(
                new GenericResponse(HttpStatus.OK.value(), null, groceryResponseList),
                HttpStatus.OK
        );
    }

    @Override
    public ResponseEntity<GenericResponse> updateGrocery(Long groceryId, UpdateGroceryRequest updateGroceryRequest) {
        Optional<Grocery> groceryData= groceryRepository.findById(groceryId);

        if(groceryData.isPresent()) {
            Grocery grocery = groceryData.get();

            if(StringUtils.isNotBlank(updateGroceryRequest.getCategory())) {
               grocery.setCategory(updateGroceryRequest.getCategory().toUpperCase());
            }

            if(StringUtils.isNotBlank(updateGroceryRequest.getName())) {
                grocery.setName(updateGroceryRequest.getName().toUpperCase());
            }

            if(StringUtils.isNotBlank(String.valueOf(updateGroceryRequest.getPrice()))) {
                grocery.setPrice(updateGroceryRequest.getPrice());
            }

            if(StringUtils.isNotBlank(String.valueOf(updateGroceryRequest.getQuantity()))){
                grocery.setQuantity(updateGroceryRequest.getQuantity());
            }

            return new ResponseEntity<>(new GenericResponse(HttpStatus.OK.value(),"Updated Successfully!!",null), HttpStatus.OK);
        }

        return new ResponseEntity<>(new GenericResponse(HttpStatus.NOT_FOUND.value(),"Item does not exist",null), HttpStatus.NOT_FOUND);
    }

    @Override
    public ResponseEntity<GenericResponse> deleteGrocery(Long groceryId) {

        Optional<Grocery> groceryDetails= groceryRepository.findById(groceryId);

        if(groceryDetails.isPresent()) {
            groceryRepository.deleteById(groceryId);
            return new ResponseEntity<>(new GenericResponse(HttpStatus.OK.value(),"Item data purged.",null), HttpStatus.OK);
        }

        return new ResponseEntity<>(new GenericResponse(HttpStatus.NOT_FOUND.value(),"No Data Found",null), HttpStatus.NOT_FOUND);
    }

    private void saveGrocery(CreateGroceryRequest createGroceryRequest) {

        Grocery grocery = new Grocery();
        grocery.setName(createGroceryRequest.getName());
        grocery.setCategory(createGroceryRequest.getCategory());
        grocery.setPrice(createGroceryRequest.getPrice());
        grocery.setQuantity(createGroceryRequest.getQuantity());
        groceryRepository.save(grocery);
    }

    private GroceryResponse setGroceryResponse(Grocery grocery){
        GroceryResponse groceryResponse = new GroceryResponse();
        groceryResponse.setName(grocery.getName());
        groceryResponse.setCategory(grocery.getCategory());
        groceryResponse.setPrice(grocery.getPrice());
        groceryResponse.setQuantity(grocery.getQuantity());

        return groceryResponse;
    }
}
