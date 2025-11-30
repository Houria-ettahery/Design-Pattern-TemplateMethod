package templates;

import javax.sound.midi.Soundbank;

public class Test {
    public static void main(String[] args) {
        Template template=new MoroccoImpl();
        System.out.println(template.perform(2,5));

        template =new SpainTemplateImpl();
        System.out.println(template.perform(2,5));

    }
}
