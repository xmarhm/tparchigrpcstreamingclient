package all.tparchigrpcstreamingclient.app.grpc;


import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.stub.StreamObserver;

public class MessageClient {

    public static void main(String[] args) {

        ManagedChannel channel = ManagedChannelBuilder
                .forAddress("localhost", 9090)
                .usePlaintext()
                .build();

        SalutationGrpc.SalutationStub asyncStub = SalutationGrpc.newStub(channel);

        StreamObserver<SalutResponse> responseObserver = new StreamObserver<>() {
            @Override
            public void onNext(SalutResponse response) {
                System.out.println("Réponse du serveur : " + response.getMessage());
            }

            @Override
            public void onError(Throwable t) {
                System.err.println("Erreur : " + t.getMessage());
            }

            @Override
            public void onCompleted() {
                System.out.println("Communication terminée.");
            }
        };

        StreamObserver<SalutRequest> requestObserver =
                asyncStub.message(responseObserver);

        try {
            requestObserver.onNext(SalutRequest.newBuilder().setName("Ahmed").build());
            requestObserver.onNext(SalutRequest.newBuilder().setName("Brahim").build());
            requestObserver.onNext(SalutRequest.newBuilder().setName("Imane").build());
            requestObserver.onCompleted();
        } catch (Exception e) {
            requestObserver.onError(e);
        }

        try { Thread.sleep(1000); } catch (InterruptedException e) { }
        channel.shutdown();
    }
}
