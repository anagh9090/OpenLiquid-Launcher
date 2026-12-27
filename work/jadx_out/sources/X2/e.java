package X2;

import a3.C0169g;
import a3.n;
import a3.q;
import e3.C1733b;
import java.io.IOException;
import java.io.StringWriter;

/* loaded from: classes.dex */
public abstract class e {
    public final String toString() {
        try {
            StringWriter stringWriter = new StringWriter();
            C1733b c1733b = new C1733b(stringWriter);
            c1733b.f21320o = true;
            n nVar = q.f4656a;
            C0169g.d(c1733b, this);
            return stringWriter.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }
}
