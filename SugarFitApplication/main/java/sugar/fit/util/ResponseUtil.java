package sugar.fit.util;

import sugar.fit.model.ResponseModel;

import java.util.UUID;
import java.util.function.Supplier;

public class ResponseUtil<K> {

    public static <K> ResponseModel<K> execute(Supplier<K> task, String logMsg){
        ResponseModel<K> responseModel = new ResponseModel<>();
        responseModel.setRequestId(String.valueOf(UUID.randomUUID()));
        try{
            K result = task.get();
            responseModel.setStatus("SUCCESS");
            responseModel.setData(result);
        } catch (Exception e) {
            responseModel.setStatus("FAILURE");
            responseModel.setErrorMsg(e.getMessage());
        }
        return responseModel;
    }
}