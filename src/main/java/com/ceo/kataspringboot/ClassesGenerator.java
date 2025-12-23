package com.ceo.kataspringboot;


import java.io.FileOutputStream;

public class ClassesGenerator {
    public static void main(String[] args) throws  Exception {
        generateInterfaces();
        generateClassesImpl();
    }

    private static void generateInterfaces() throws Exception {
        for (var i = 1 ; i < 50_000 ; i++) {
            var nameFile = "/home/maequise/project/kata-spring-boot/src/main/java/com/ceo/kataspringboot/huge/HugeService_" + i;
            var fileOutput = new FileOutputStream(nameFile + ".java");

            var builder = new StringBuilder();

            builder.append("package com.ceo.kataspringboot.huge;\n\n");

            builder.append("public interface HugeService_" + i + "{\n");
            builder.append("}");

            fileOutput.write(builder.toString().getBytes());

            fileOutput.flush();
        }
    }

    private static void generateClassesImpl() throws Exception {
        for (var i = 1 ; i < 50_000 ; i++) {
            var nameFile = "/home/maequise/project/kata-spring-boot/src/main/java/com/ceo/kataspringboot/huge/impl/HugeServiceImpl_" + i;
            var fileOutput = new FileOutputStream(nameFile + ".java");

            var builder = new StringBuilder();

            builder.append("package com.ceo.kataspringboot.huge.impl;\n\n");
            builder.append("import org.springframework.stereotype.Service;\n");
            builder.append("import org.springframework.beans.factory.annotation.Autowired;\n\n");
            builder.append("import com.ceo.kataspringboot.huge.HugeService_" + i+";\n\n");
            builder.append("import com.ceo.kataspringboot.repositories.ParentRepository;\n\n");

            builder.append("@Service\n");
            builder.append("public class HugeServiceImpl_" + i + " implements HugeService_"+i+"{\n");
            builder.append("@Autowired\n");
            builder.append("private ParentRepository parentRepository;");
            builder.append("}");

            fileOutput.write(builder.toString().getBytes());

            fileOutput.flush();
        }

    }
}
