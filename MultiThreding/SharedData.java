class SharedData {

    volatile boolean running = true;

    void work() {

        while (running) {
            System.out.print("Working..");
        }

        System.out.println("Stopped");
    }
}