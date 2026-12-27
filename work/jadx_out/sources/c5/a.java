package c5;

import com.bumptech.glide.e;
import java.security.GeneralSecurityException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;

/* loaded from: classes.dex */
public final class a extends e {
    public final d e;

    public a(d dVar) {
        this.e = dVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof a) && ((a) obj).e.equals(this.e)) {
            return true;
        }
        return false;
    }

    @Override // com.bumptech.glide.e
    public final List f(String str, List list) {
        ArrayDeque arrayDeque = new ArrayDeque(list);
        ArrayList arrayList = new ArrayList();
        arrayList.add((Certificate) arrayDeque.removeFirst());
        boolean z5 = false;
        for (int i6 = 0; i6 < 9; i6++) {
            X509Certificate x509Certificate = (X509Certificate) arrayList.get(arrayList.size() - 1);
            X509Certificate a6 = this.e.a(x509Certificate);
            if (a6 != null) {
                if (arrayList.size() > 1 || !x509Certificate.equals(a6)) {
                    arrayList.add(a6);
                }
                if (a6.getIssuerDN().equals(a6.getSubjectDN())) {
                    try {
                        a6.verify(a6.getPublicKey());
                    } catch (GeneralSecurityException unused) {
                        z5 = true;
                    }
                }
                z5 = true;
            } else {
                Iterator it = arrayDeque.iterator();
                while (it.hasNext()) {
                    X509Certificate x509Certificate2 = (X509Certificate) it.next();
                    if (x509Certificate.getIssuerDN().equals(x509Certificate2.getSubjectDN())) {
                        try {
                            x509Certificate.verify(x509Certificate2.getPublicKey());
                            it.remove();
                            arrayList.add(x509Certificate2);
                        } catch (GeneralSecurityException unused2) {
                        }
                    }
                }
                if (!z5) {
                    throw new SSLPeerUnverifiedException("Failed to find a trusted cert that signed " + x509Certificate);
                }
            }
            return arrayList;
        }
        throw new SSLPeerUnverifiedException("Certificate chain too long: " + arrayList);
    }

    public final int hashCode() {
        return this.e.hashCode();
    }
}
