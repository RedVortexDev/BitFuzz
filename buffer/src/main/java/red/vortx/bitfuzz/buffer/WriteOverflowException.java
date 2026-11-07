// This file is part of BitFuzz.
// SPDX-FileCopyrightText: 2026 RedVortexDev
// SPDX-License-Identifier: Apache-2.0

package red.vortx.bitfuzz.buffer;

/// Thrown when a [ByteWriter] writes past its [writable][ByteWriter#writable()] bytes.
public final class WriteOverflowException extends RuntimeException {

    public WriteOverflowException(final String message) {
        super(message);
    }

}
