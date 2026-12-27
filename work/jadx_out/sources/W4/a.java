package W4;

import T4.C0126g;
import T4.C0127h;
import T4.C0128i;
import T4.C0129j;
import T4.C0131l;
import java.net.UnknownServiceException;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLSocket;

/* loaded from: classes.dex */
public final class a implements G1.d {

    /* renamed from: a, reason: collision with root package name */
    public boolean f3935a;

    /* renamed from: b, reason: collision with root package name */
    public int f3936b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f3937c;

    /* renamed from: d, reason: collision with root package name */
    public final Collection f3938d;

    public a(HashSet hashSet, boolean z5, int i6, boolean z6) {
        this.f3938d = hashSet;
        this.f3935a = z5;
        this.f3936b = i6;
        this.f3937c = z6;
    }

    @Override // G1.d
    public boolean a() {
        return this.f3937c;
    }

    @Override // G1.d
    public boolean b() {
        return this.f3935a;
    }

    @Override // G1.d
    public Set c() {
        return (HashSet) this.f3938d;
    }

    @Override // G1.d
    public int d() {
        return this.f3936b;
    }

    public C0129j e(SSLSocket sSLSocket) {
        C0129j c0129j;
        boolean z5;
        String[] enabledCipherSuites;
        String[] enabledProtocols;
        int i6 = this.f3936b;
        List list = (List) this.f3938d;
        int size = list.size();
        while (true) {
            if (i6 < size) {
                c0129j = (C0129j) list.get(i6);
                if (c0129j.a(sSLSocket)) {
                    this.f3936b = i6 + 1;
                    break;
                }
                i6++;
            } else {
                c0129j = null;
                break;
            }
        }
        if (c0129j != null) {
            int i7 = this.f3936b;
            while (true) {
                if (i7 < list.size()) {
                    if (((C0129j) list.get(i7)).a(sSLSocket)) {
                        z5 = true;
                        break;
                    }
                    i7++;
                } else {
                    z5 = false;
                    break;
                }
            }
            this.f3935a = z5;
            C0131l c0131l = C0131l.f3435c;
            boolean z6 = this.f3937c;
            c0131l.getClass();
            String[] strArr = c0129j.f3420c;
            if (strArr != null) {
                enabledCipherSuites = U4.b.l(C0127h.f3396b, sSLSocket.getEnabledCipherSuites(), strArr);
            } else {
                enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
            }
            String[] strArr2 = c0129j.f3421d;
            if (strArr2 != null) {
                enabledProtocols = U4.b.l(U4.b.f3592i, sSLSocket.getEnabledProtocols(), strArr2);
            } else {
                enabledProtocols = sSLSocket.getEnabledProtocols();
            }
            String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
            C0126g c0126g = C0127h.f3396b;
            byte[] bArr = U4.b.f3586a;
            int length = supportedCipherSuites.length;
            int i8 = 0;
            while (true) {
                if (i8 < length) {
                    if (c0126g.compare(supportedCipherSuites[i8], "TLS_FALLBACK_SCSV") == 0) {
                        break;
                    }
                    i8++;
                } else {
                    i8 = -1;
                    break;
                }
            }
            if (z6 && i8 != -1) {
                String str = supportedCipherSuites[i8];
                int length2 = enabledCipherSuites.length;
                String[] strArr3 = new String[1 + length2];
                System.arraycopy(enabledCipherSuites, 0, strArr3, 0, enabledCipherSuites.length);
                strArr3[length2] = str;
                enabledCipherSuites = strArr3;
            }
            C0128i c0128i = new C0128i(c0129j);
            c0128i.b(enabledCipherSuites);
            c0128i.d(enabledProtocols);
            C0129j c0129j2 = new C0129j(c0128i);
            String[] strArr4 = c0129j2.f3421d;
            if (strArr4 != null) {
                sSLSocket.setEnabledProtocols(strArr4);
            }
            String[] strArr5 = c0129j2.f3420c;
            if (strArr5 != null) {
                sSLSocket.setEnabledCipherSuites(strArr5);
            }
            return c0129j;
        }
        throw new UnknownServiceException("Unable to find acceptable protocols. isFallback=" + this.f3937c + ", modes=" + list + ", supported protocols=" + Arrays.toString(sSLSocket.getEnabledProtocols()));
    }

    public a(List list) {
        this.f3936b = 0;
        this.f3938d = list;
    }
}
