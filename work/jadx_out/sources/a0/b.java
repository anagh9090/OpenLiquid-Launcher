package a0;

import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;
import k0.AbstractC1854a;

/* loaded from: classes.dex */
public class b extends InputStream implements DataInput {

    /* renamed from: k, reason: collision with root package name */
    public final DataInputStream f4521k;

    /* renamed from: l, reason: collision with root package name */
    public int f4522l;

    /* renamed from: m, reason: collision with root package name */
    public ByteOrder f4523m;

    /* renamed from: n, reason: collision with root package name */
    public byte[] f4524n;

    /* renamed from: o, reason: collision with root package name */
    public final int f4525o;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public b(byte[] bArr) {
        this(r0, 0);
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        this.f4525o = bArr.length;
    }

    public final void a(int i6) {
        int i7 = 0;
        while (i7 < i6) {
            DataInputStream dataInputStream = this.f4521k;
            int i8 = i6 - i7;
            int skip = (int) dataInputStream.skip(i8);
            if (skip <= 0) {
                if (this.f4524n == null) {
                    this.f4524n = new byte[8192];
                }
                skip = dataInputStream.read(this.f4524n, 0, Math.min(8192, i8));
                if (skip == -1) {
                    throw new EOFException(AbstractC1854a.n(i6, "Reached EOF while skipping ", " bytes."));
                }
            }
            i7 += skip;
        }
        this.f4522l += i7;
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.f4521k.available();
    }

    @Override // java.io.InputStream
    public final void mark(int i6) {
        throw new UnsupportedOperationException("Mark is currently unsupported");
    }

    @Override // java.io.InputStream
    public final int read() {
        this.f4522l++;
        return this.f4521k.read();
    }

    @Override // java.io.DataInput
    public final boolean readBoolean() {
        this.f4522l++;
        return this.f4521k.readBoolean();
    }

    @Override // java.io.DataInput
    public final byte readByte() {
        this.f4522l++;
        int read = this.f4521k.read();
        if (read >= 0) {
            return (byte) read;
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public final char readChar() {
        this.f4522l += 2;
        return this.f4521k.readChar();
    }

    @Override // java.io.DataInput
    public final double readDouble() {
        return Double.longBitsToDouble(readLong());
    }

    @Override // java.io.DataInput
    public final float readFloat() {
        return Float.intBitsToFloat(readInt());
    }

    @Override // java.io.DataInput
    public final void readFully(byte[] bArr, int i6, int i7) {
        this.f4522l += i7;
        this.f4521k.readFully(bArr, i6, i7);
    }

    @Override // java.io.DataInput
    public final int readInt() {
        this.f4522l += 4;
        DataInputStream dataInputStream = this.f4521k;
        int read = dataInputStream.read();
        int read2 = dataInputStream.read();
        int read3 = dataInputStream.read();
        int read4 = dataInputStream.read();
        if ((read | read2 | read3 | read4) >= 0) {
            ByteOrder byteOrder = this.f4523m;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (read4 << 24) + (read3 << 16) + (read2 << 8) + read;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (read << 24) + (read2 << 16) + (read3 << 8) + read4;
            }
            throw new IOException("Invalid byte order: " + this.f4523m);
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public final String readLine() {
        return null;
    }

    @Override // java.io.DataInput
    public final long readLong() {
        long j6;
        long j7;
        this.f4522l += 8;
        DataInputStream dataInputStream = this.f4521k;
        int read = dataInputStream.read();
        int read2 = dataInputStream.read();
        int read3 = dataInputStream.read();
        int read4 = dataInputStream.read();
        int read5 = dataInputStream.read();
        int read6 = dataInputStream.read();
        int read7 = dataInputStream.read();
        int read8 = dataInputStream.read();
        if ((read | read2 | read3 | read4 | read5 | read6 | read7 | read8) >= 0) {
            ByteOrder byteOrder = this.f4523m;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                j6 = (read8 << 56) + (read7 << 48) + (read6 << 40) + (read5 << 32) + (read4 << 24) + (read3 << 16) + (read2 << 8);
                j7 = read;
            } else if (byteOrder == ByteOrder.BIG_ENDIAN) {
                j6 = (read << 56) + (read2 << 48) + (read3 << 40) + (read4 << 32) + (read5 << 24) + (read6 << 16) + (read7 << 8);
                j7 = read8;
            } else {
                throw new IOException("Invalid byte order: " + this.f4523m);
            }
            return j6 + j7;
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public final short readShort() {
        this.f4522l += 2;
        DataInputStream dataInputStream = this.f4521k;
        int read = dataInputStream.read();
        int read2 = dataInputStream.read();
        if ((read | read2) >= 0) {
            ByteOrder byteOrder = this.f4523m;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (short) ((read2 << 8) + read);
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (short) ((read << 8) + read2);
            }
            throw new IOException("Invalid byte order: " + this.f4523m);
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public final String readUTF() {
        this.f4522l += 2;
        return this.f4521k.readUTF();
    }

    @Override // java.io.DataInput
    public final int readUnsignedByte() {
        this.f4522l++;
        return this.f4521k.readUnsignedByte();
    }

    @Override // java.io.DataInput
    public final int readUnsignedShort() {
        this.f4522l += 2;
        DataInputStream dataInputStream = this.f4521k;
        int read = dataInputStream.read();
        int read2 = dataInputStream.read();
        if ((read | read2) >= 0) {
            ByteOrder byteOrder = this.f4523m;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (read2 << 8) + read;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (read << 8) + read2;
            }
            throw new IOException("Invalid byte order: " + this.f4523m);
        }
        throw new EOFException();
    }

    @Override // java.io.InputStream
    public final void reset() {
        throw new UnsupportedOperationException("Reset is currently unsupported");
    }

    @Override // java.io.DataInput
    public final int skipBytes(int i6) {
        throw new UnsupportedOperationException("skipBytes is currently unsupported");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(InputStream inputStream) {
        this(inputStream, 0);
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i6, int i7) {
        int read = this.f4521k.read(bArr, i6, i7);
        this.f4522l += read;
        return read;
    }

    @Override // java.io.DataInput
    public final void readFully(byte[] bArr) {
        this.f4522l += bArr.length;
        this.f4521k.readFully(bArr);
    }

    public b(InputStream inputStream, int i6) {
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        this.f4521k = dataInputStream;
        dataInputStream.mark(0);
        this.f4522l = 0;
        this.f4523m = byteOrder;
        this.f4525o = inputStream instanceof b ? ((b) inputStream).f4525o : -1;
    }
}
