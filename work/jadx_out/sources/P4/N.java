package P4;

import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final class N extends CancellationException {

    /* renamed from: k, reason: collision with root package name */
    public final transient V f2601k;

    public N(String str, Throwable th, V v5) {
        super(str);
        this.f2601k = v5;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof N) {
                N n2 = (N) obj;
                if (!I4.d.a(n2.getMessage(), getMessage()) || !I4.d.a(n2.f2601k, this.f2601k) || !I4.d.a(n2.getCause(), getCause())) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public final int hashCode() {
        int i6;
        String message = getMessage();
        I4.d.b(message);
        int hashCode = (this.f2601k.hashCode() + (message.hashCode() * 31)) * 31;
        Throwable cause = getCause();
        if (cause != null) {
            i6 = cause.hashCode();
        } else {
            i6 = 0;
        }
        return hashCode + i6;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return super.toString() + "; job=" + this.f2601k;
    }
}
