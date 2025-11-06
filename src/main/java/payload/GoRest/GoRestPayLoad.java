package payload.GoRest;

public class GoRestPayLoad {


    public static String getCreateUserGoRESTPayload()
    {
        return "  {\n" +
                "        \"name\": \"Charulata Deshmukh\",\n" +
                "        \"email\": \"charulata_deshmukh@fisher.test\",\n" +
                "        \"gender\": \"female\",\n" +
                "        \"status\": \"active\"\n" +
                "    }";
    }

    public static String getCreateUserGoRESTPayload(String name,String email,String gender,String status)
    {
        return "  {\n" +
                "        \"name\": \""+name+"\",\n" +
                "        \"email\": \""+email+"\",\n" +
                "        \"gender\": \""+gender+"\",\n" +
                "        \"status\": \""+status+"\"\n" +
                "    }";
    }
}
