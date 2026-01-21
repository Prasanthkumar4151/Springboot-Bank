package com.example.Bank;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bank")
public class BankController {
    @Autowired
    private BankRepository bankRepository;

    @GetMapping("/read")
    public List<Bank> getBankdetails(){
        return bankRepository.findAll();
    }
    @GetMapping("/{C_id}")
    public Bank getbanjdetailbyid(@PathVariable Integer C_id){
        return bankRepository.findById(C_id).orElse(null);
    }
    @PostMapping("/insert")
    public List<Bank> insertBankdetails(@RequestBody List<Bank> objbank){
        return bankRepository.saveAll(objbank);
    }
    @PutMapping("/update/{C_id}")
    public Bank updatebankdetails(@PathVariable Integer C_id,@RequestBody Bank newdata){

        Bank r=bankRepository.findById(C_id).orElse(null);
        r.setC_name(newdata.getC_name());
        r.setIfsc(newdata.getIfsc());
        r.setAcc_no(newdata.getAcc_no());
        return bankRepository.save(r);

    }
    @DeleteMapping("/delete/{C_id}")
    public  String deletebankdetails(@PathVariable Integer C_id){
         bankRepository.deleteById(C_id);
         return "Successfully Deleted" ;
    }

}
