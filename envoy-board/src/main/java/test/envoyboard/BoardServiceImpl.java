package test.envoyboard;

import com.example.grpc.board.BoardServiceGrpc;
import com.example.grpc.board.GetPostRequest;
import com.example.grpc.board.GetPostResponse;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;

@GrpcService
public class BoardServiceImpl extends BoardServiceGrpc.BoardServiceImplBase {
    @Override
    public void getPost(GetPostRequest request, StreamObserver<GetPostResponse> responseObserver) {
        GetPostResponse response = GetPostResponse.newBuilder()
                .setPostId(request.getPostId())
                .setTitle("공지사항")
                .setContent("Envoy gRPC-JSON Transcoder가 성공적으로 연결되었습니다.")
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}
