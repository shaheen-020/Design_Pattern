package FacadePattern;

interface Video {
    void service(String data);
}

class UploadVideo implements Video {
    @Override
    public void service(String data) {
        System.out.println("Video is starting uploaded to see early " + data);
    }
}

class ProcessingVideo implements Video {
    @Override
    public void service(String data) {
        System.out.println("Video is processing. Please wait for " + data);
    }
}

class NotifyVideo implements Video {
    @Override
    public void service(String data) {
        System.out.println("Notifying subscribers about " + data);
    }
}

public class Youtube {
    private Video upVideo;
    private Video prVideo;
    private Video nVideo;

    public Youtube() {
        upVideo = new UploadVideo();
        prVideo = new ProcessingVideo();
        nVideo = new NotifyVideo();
    }

    public void showUpload(String data) {
        upVideo.service(data);
    }

    public void showProcessing(String data) {
        prVideo.service(data);
    }

    public void showNotify(String data) {
        nVideo.service(data);
    }

    public static void main(String[] args) {
        Youtube youtube = new Youtube();
        youtube.showUpload("'interesting Movie'.");
        youtube.showProcessing("'Tutorial'.");
        youtube.showNotify("'good observation'.");
    }
}
