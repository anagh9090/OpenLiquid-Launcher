package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;

/* renamed from: com.google.android.gms.internal.ads.oA, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1033oA extends Jr {

    /* renamed from: o, reason: collision with root package name */
    public final byte[] f13348o;

    /* renamed from: p, reason: collision with root package name */
    public final DatagramPacket f13349p;

    /* renamed from: q, reason: collision with root package name */
    public Uri f13350q;

    /* renamed from: r, reason: collision with root package name */
    public DatagramSocket f13351r;

    /* renamed from: s, reason: collision with root package name */
    public MulticastSocket f13352s;

    /* renamed from: t, reason: collision with root package name */
    public InetAddress f13353t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f13354u;

    /* renamed from: v, reason: collision with root package name */
    public int f13355v;

    public C1033oA() {
        super(true);
        byte[] bArr = new byte[2000];
        this.f13348o = bArr;
        this.f13349p = new DatagramPacket(bArr, 0, 2000);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0447at
    public final long d(C1455xu c1455xu) {
        Uri uri = c1455xu.f15463a;
        this.f13350q = uri;
        String host = uri.getHost();
        host.getClass();
        int port = this.f13350q.getPort();
        h(c1455xu);
        try {
            this.f13353t = InetAddress.getByName(host);
            InetSocketAddress inetSocketAddress = new InetSocketAddress(this.f13353t, port);
            if (this.f13353t.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(inetSocketAddress);
                this.f13352s = multicastSocket;
                multicastSocket.joinGroup(this.f13353t);
                this.f13351r = this.f13352s;
            } else {
                this.f13351r = new DatagramSocket(inetSocketAddress);
            }
            this.f13351r.setSoTimeout(8000);
            this.f13354u = true;
            k(c1455xu);
            return -1L;
        } catch (IOException e) {
            throw new C1059ot(2001, e);
        } catch (SecurityException e4) {
            throw new C1059ot(2006, e4);
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0469bE
    public final int e(byte[] bArr, int i6, int i7) {
        if (i7 == 0) {
            return 0;
        }
        int i8 = this.f13355v;
        DatagramPacket datagramPacket = this.f13349p;
        if (i8 == 0) {
            try {
                DatagramSocket datagramSocket = this.f13351r;
                if (datagramSocket != null) {
                    datagramSocket.receive(datagramPacket);
                    int length = datagramPacket.getLength();
                    this.f13355v = length;
                    y(length);
                } else {
                    throw null;
                }
            } catch (SocketTimeoutException e) {
                throw new C1059ot(2002, e);
            } catch (IOException e4) {
                throw new C1059ot(2001, e4);
            }
        }
        int length2 = datagramPacket.getLength();
        int i9 = this.f13355v;
        int min = Math.min(i9, i7);
        System.arraycopy(this.f13348o, length2 - i9, bArr, i6, min);
        this.f13355v -= min;
        return min;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0447at
    public final Uri f() {
        return this.f13350q;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0447at
    public final void j() {
        InetAddress inetAddress;
        this.f13350q = null;
        MulticastSocket multicastSocket = this.f13352s;
        if (multicastSocket != null) {
            try {
                inetAddress = this.f13353t;
            } catch (IOException unused) {
            }
            if (inetAddress != null) {
                multicastSocket.leaveGroup(inetAddress);
                this.f13352s = null;
            } else {
                throw null;
            }
        }
        DatagramSocket datagramSocket = this.f13351r;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.f13351r = null;
        }
        this.f13353t = null;
        this.f13355v = 0;
        if (this.f13354u) {
            this.f13354u = false;
            g();
        }
    }
}
