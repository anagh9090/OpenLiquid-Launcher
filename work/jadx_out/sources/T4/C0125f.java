package T4;

import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLPeerUnverifiedException;
import k0.AbstractC1854a;

/* renamed from: T4.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0125f {

    /* renamed from: c, reason: collision with root package name */
    public static final C0125f f3393c = new C0125f(new LinkedHashSet(new ArrayList()), null);

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f3394a;

    /* renamed from: b, reason: collision with root package name */
    public final com.bumptech.glide.e f3395b;

    public C0125f(LinkedHashSet linkedHashSet, com.bumptech.glide.e eVar) {
        this.f3394a = linkedHashSet;
        this.f3395b = eVar;
    }

    public static String b(X509Certificate x509Certificate) {
        if (AbstractC1854a.v(x509Certificate)) {
            StringBuilder sb = new StringBuilder("sha256/");
            try {
                d5.i f6 = d5.i.f(MessageDigest.getInstance("SHA-256").digest(d5.i.f(x509Certificate.getPublicKey().getEncoded()).f21223k));
                byte[] bArr = d5.s.f21253c;
                byte[] bArr2 = f6.f21223k;
                byte[] bArr3 = new byte[((bArr2.length + 2) / 3) * 4];
                int length = bArr2.length - (bArr2.length % 3);
                int i6 = 0;
                for (int i7 = 0; i7 < length; i7 += 3) {
                    bArr3[i6] = bArr[(bArr2[i7] & 255) >> 2];
                    int i8 = i7 + 1;
                    bArr3[i6 + 1] = bArr[((bArr2[i7] & 3) << 4) | ((bArr2[i8] & 255) >> 4)];
                    int i9 = i6 + 3;
                    int i10 = (bArr2[i8] & 15) << 2;
                    int i11 = i7 + 2;
                    bArr3[i6 + 2] = bArr[i10 | ((bArr2[i11] & 255) >> 6)];
                    i6 += 4;
                    bArr3[i9] = bArr[bArr2[i11] & 63];
                }
                int length2 = bArr2.length % 3;
                if (length2 != 1) {
                    if (length2 == 2) {
                        bArr3[i6] = bArr[(bArr2[length] & 255) >> 2];
                        int i12 = (bArr2[length] & 3) << 4;
                        int i13 = length + 1;
                        bArr3[i6 + 1] = bArr[((bArr2[i13] & 255) >> 4) | i12];
                        bArr3[i6 + 2] = bArr[(bArr2[i13] & 15) << 2];
                        bArr3[i6 + 3] = 61;
                    }
                } else {
                    bArr3[i6] = bArr[(bArr2[length] & 255) >> 2];
                    bArr3[i6 + 1] = bArr[(bArr2[length] & 3) << 4];
                    bArr3[i6 + 2] = 61;
                    bArr3[i6 + 3] = 61;
                }
                try {
                    sb.append(new String(bArr3, "US-ASCII"));
                    return sb.toString();
                } catch (UnsupportedEncodingException e) {
                    throw new AssertionError(e);
                }
            } catch (NoSuchAlgorithmException e4) {
                throw new AssertionError(e4);
            }
        }
        throw new IllegalArgumentException("Certificate pinning requires X509 certificates");
    }

    public final void a(String str, List list) {
        List list2 = Collections.EMPTY_LIST;
        Iterator it = this.f3394a.iterator();
        if (!it.hasNext()) {
            if (list2.isEmpty()) {
                return;
            }
            com.bumptech.glide.e eVar = this.f3395b;
            if (eVar != null) {
                list = eVar.f(str, list);
            }
            int size = list.size();
            for (int i6 = 0; i6 < size; i6++) {
                if (list2.size() > 0) {
                    list2.get(0).getClass();
                    throw new ClassCastException();
                }
            }
            StringBuilder sb = new StringBuilder("Certificate pinning failure!\n  Peer certificate chain:");
            int size2 = list.size();
            for (int i7 = 0; i7 < size2; i7++) {
                X509Certificate x509Certificate = (X509Certificate) list.get(i7);
                sb.append("\n    ");
                sb.append(b(x509Certificate));
                sb.append(": ");
                sb.append(x509Certificate.getSubjectDN().getName());
            }
            sb.append("\n  Pinned certificates for ");
            sb.append(str);
            sb.append(":");
            int size3 = list2.size();
            for (int i8 = 0; i8 < size3; i8++) {
                if (list2.get(i8) == null) {
                    sb.append("\n    null");
                } else {
                    throw new ClassCastException();
                }
            }
            throw new SSLPeerUnverifiedException(sb.toString());
        }
        throw AbstractC1854a.m(it);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof C0125f) {
                C0125f c0125f = (C0125f) obj;
                if (Objects.equals(this.f3395b, c0125f.f3395b) && this.f3394a.equals(c0125f.f3394a)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f3394a.hashCode() + (Objects.hashCode(this.f3395b) * 31);
    }
}
