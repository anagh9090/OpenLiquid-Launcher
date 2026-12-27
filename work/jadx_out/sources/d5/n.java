package d5;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public abstract class n {

    /* renamed from: a, reason: collision with root package name */
    public static final Logger f21236a = Logger.getLogger(n.class.getName());

    public static a a(Socket socket) {
        if (socket != null) {
            if (socket.getOutputStream() != null) {
                W4.i iVar = new W4.i(2, socket);
                OutputStream outputStream = socket.getOutputStream();
                if (outputStream != null) {
                    return new a(iVar, new a(iVar, outputStream, 1), 0);
                }
                throw new IllegalArgumentException("out == null");
            }
            throw new IOException("socket's output stream == null");
        }
        throw new IllegalArgumentException("socket == null");
    }

    public static b b(Socket socket) {
        if (socket != null) {
            if (socket.getInputStream() != null) {
                W4.i iVar = new W4.i(2, socket);
                InputStream inputStream = socket.getInputStream();
                if (inputStream != null) {
                    return new b(iVar, new b(iVar, inputStream));
                }
                throw new IllegalArgumentException("in == null");
            }
            throw new IOException("socket's input stream == null");
        }
        throw new IllegalArgumentException("socket == null");
    }
}
