    package DesignPatterns.BehavioralDesignPattern.MementoPattern;

    //Originator
    public class TextEditor {

        private String content;

        //Write
        public void setContent(String content){
            this.content = content;
        }


        //save
        public EditorMomento save() {
            return new EditorMomento(content);
        }

        //Restore/undo (Memento->update the state of current content)
        public void restore(EditorMomento memento){
            content = memento.getSavedContent();
        }

        //getx
        public String getContent(){
            return content;
        }
    }
