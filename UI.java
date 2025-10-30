public class UI {
    private final SetList setList;

    public UI(SetList setList) {
        this.setList = setList;
    }

    public void start() {
        System.out.println("Bienvenido al gestor de armaduras más pocho de la historia. ¿Qué deseas hacer?:");
        addSpace();
        
        while(true) {
            addSpace();

            int action = InputManagement.readInt("1) Create a New Set. \n2) Check Created Sets. \n3) Exit.");

            switch (action) {
                case 1:
                    addSpace();
                    String weaponSlot = InputManagement.readString("WEAPON: ");
                    String headSlot = InputManagement.readString("HEAD: ");
                    String chestSlot = InputManagement.readString("CHEST: ");
                    String armsSlot = InputManagement.readString("ARMS: ");
                    String waistSlot = InputManagement.readString("WAIST: ");
                    String legsSlot = InputManagement.readString("LEGS: ");

                    ArmorSet set = new ArmorSet(weaponSlot, headSlot, chestSlot, armsSlot, waistSlot, legsSlot);


                    String setName = InputManagement.readString("Set name: ");
                    addSpace();
                    setList.addSet(setName, set);
                    addSpace();
             
                    break;
                    
                case 2:
                    // Comprobar set //
                    String checkedSet = InputManagement.readString("Set name: ");
                    addSpace();

                    int checkedStatus = setList.checkSet(checkedSet);

                    addSpace();

                    // Opciones de modificación de Set //
                    if (checkedStatus == 0) {
                        addSpace();
                        action = InputManagement.readInt("1) Modify Set. \n2) Delete Set. \n3) Go Back.");

                        switch (action) {
                            case 1 -> {
                                addSpace();
                                addSpace();

                                action = InputManagement.readInt("1) Weapon. \n2) Head. \n3) Chest. \n4) Arms. \n5) Waist. \n6) Legs.");
                                String newPiece = InputManagement.readString("New Piece: ");

                                setList.modifySet(checkedSet, action, newPiece);

                                addSpace();
                                System.out.println("Set modified!");
                                addSpace();
                            }
                            case 2 -> {
                                boolean confirmation = InputManagement.readConfirmation("Are you sure you want to the delete the set " + checkedSet);
                                if (confirmation) {
                                    setList.deleteSet(checkedSet);
                                }
                            }
                        }
                    }
                    break;

                case 3:
                    System.out.println("¡Hasta la próxima!");
                    System.exit(0);
                default:
                    System.out.println("Opción incorrecta.");
            }

        }

    }

    public void addSpace() {
        System.out.println();
        System.out.println("===============================================");
        System.out.println();

    }
}
