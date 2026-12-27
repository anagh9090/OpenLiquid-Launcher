package com.luutinhit.weather.network;

import java.net.InetAddress;
import java.net.Socket;
import java.util.ArrayList;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* loaded from: classes.dex */
public final class b extends SSLSocketFactory {

    /* renamed from: a, reason: collision with root package name */
    public final SSLSocketFactory f20905a;

    public b(SSLSocketFactory sSLSocketFactory) {
        this.f20905a = sSLSocketFactory;
    }

    public static void a(Socket socket) {
        SSLSocket sSLSocket;
        String[] supportedProtocols;
        if ((socket instanceof SSLSocket) && (supportedProtocols = (sSLSocket = (SSLSocket) socket).getSupportedProtocols()) != null && supportedProtocols.length > 0) {
            ArrayList arrayList = new ArrayList();
            for (String str : supportedProtocols) {
                if ("TLSv1.2".equalsIgnoreCase(str) || "TLSv1.3".equalsIgnoreCase(str)) {
                    arrayList.add(str);
                }
            }
            if (arrayList.isEmpty()) {
                for (String str2 : supportedProtocols) {
                    if (str2 != null && str2.startsWith("TLS")) {
                        arrayList.add(str2);
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                try {
                    sSLSocket.setEnabledProtocols((String[]) arrayList.toArray(new String[0]));
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final Socket createSocket(Socket socket, String str, int i6, boolean z5) {
        Socket createSocket = this.f20905a.createSocket(socket, str, i6, z5);
        a(createSocket);
        return createSocket;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final String[] getDefaultCipherSuites() {
        return this.f20905a.getDefaultCipherSuites();
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final String[] getSupportedCipherSuites() {
        return this.f20905a.getSupportedCipherSuites();
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(String str, int i6) {
        Socket createSocket = this.f20905a.createSocket(str, i6);
        a(createSocket);
        return createSocket;
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(String str, int i6, InetAddress inetAddress, int i7) {
        Socket createSocket = this.f20905a.createSocket(str, i6, inetAddress, i7);
        a(createSocket);
        return createSocket;
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(InetAddress inetAddress, int i6) {
        Socket createSocket = this.f20905a.createSocket(inetAddress, i6);
        a(createSocket);
        return createSocket;
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(InetAddress inetAddress, int i6, InetAddress inetAddress2, int i7) {
        Socket createSocket = this.f20905a.createSocket(inetAddress, i6, inetAddress2, i7);
        a(createSocket);
        return createSocket;
    }
}
