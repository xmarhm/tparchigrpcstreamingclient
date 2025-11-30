package all.tparchigrpcstreamingclient.app.grpc;
import io.grpc.stub.StreamObserver;

public class MessageService extends SalutationGrpc.SalutationImplBase {

    @Override
    public StreamObserver<SalutRequest> message(StreamObserver<SalutResponse> responseObserver) {

        return new StreamObserver<>() {
            StringBuilder names = new StringBuilder();

            @Override
            public void onNext(SalutRequest request) {
                names.append(request.getName()).append(", ");
            }

            @Override
            public void onError(Throwable t) {
                System.err.println("Erreur reçue : " + t.getMessage());
            }

            @Override
            public void onCompleted() {
                String responseMessage = "Salut à tous : " + names;
                SalutResponse response = SalutResponse.newBuilder()
                        .setMessage(responseMessage)
                        .build();
                responseObserver.onNext(response);
                responseObserver.onCompleted();
            }
        };
    }
}
