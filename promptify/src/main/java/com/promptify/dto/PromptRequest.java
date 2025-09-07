//package com.promptify.dto;
//
//import lombok.Data;
//
//@Data
//public class PromptRequest {
//    private String category;
//    private String userInput;
//}


//new
package com.promptify.dto;

public class PromptRequest {
    private String category;
    private String input;

    public String getCategory() {
        return category;
    }
    public void setCategory(String category) {
        this.category = category;
    }

    public String getInput() {
        return input;
    }
    public void setInput(String input) {
        this.input = input;
    }
}
