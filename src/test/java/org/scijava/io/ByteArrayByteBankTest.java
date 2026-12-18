/*
 * #%L
 * SciJava Common shared library for SciJava software.
 * %%
 * Copyright (C) 2009 - 2026 SciJava developers.
 * %%
 * Redistribution and use in source and binary forms, with or without
 * modification, are permitted provided that the following conditions are met:
 * 
 * 1. Redistributions of source code must retain the above copyright notice,
 *    this list of conditions and the following disclaimer.
 * 2. Redistributions in binary form must reproduce the above copyright notice,
 *    this list of conditions and the following disclaimer in the documentation
 *    and/or other materials provided with the distribution.
 * 
 * THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS"
 * AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE
 * IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE
 * ARE DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT HOLDERS OR CONTRIBUTORS BE
 * LIABLE FOR ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR
 * CONSEQUENTIAL DAMAGES (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF
 * SUBSTITUTE GOODS OR SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS
 * INTERRUPTION) HOWEVER CAUSED AND ON ANY THEORY OF LIABILITY, WHETHER IN
 * CONTRACT, STRICT LIABILITY, OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE)
 * ARISING IN ANY WAY OUT OF THE USE OF THIS SOFTWARE, EVEN IF ADVISED OF THE
 * POSSIBILITY OF SUCH DAMAGE.
 * #L%
 */

package org.scijava.io;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;

import org.junit.Test;
import org.scijava.util.ByteArray;

/**
 * Tests {@link ByteArrayByteBank}
 *
 * @author Gabriel Einsdorf
 * @see ByteBankTest
 */
public class ByteArrayByteBankTest extends ByteBankTest {

	@Override
	public ByteBank createByteBank() {
		return new ByteArrayByteBank();
	}

	@Test(expected = ArrayIndexOutOfBoundsException.class)
	public void testCreateByteBankWithCapacity() {
		ByteArrayByteBank bank = new ByteArrayByteBank(50);
		bank.getByte(0);
	}

	@Test
	public void testOverwriteWithinWrappedArray() {
		final byte[] bytes = { 1, 2, 3, 4 };
		final ByteArray buffer = new ByteArray(bytes);
		final ByteBank bank = new ByteArrayByteBank(buffer);

		bank.setBytes(1, new byte[] { 9, 8, 7 }, 1, 2);

		assertSame(bytes, buffer.getArray());
		assertArrayEquals(new byte[] { 1, 8, 7, 4 }, bytes);
		assertEquals(4, buffer.size());
		assertEquals(4, bank.size());
	}

	@Test
	public void testOverwriteExtendsOnlyToWriteEnd() {
		final ByteArray buffer = new ByteArray(new byte[] { 1, 2, 3, 4 });
		final ByteBank bank = new ByteArrayByteBank(buffer);

		bank.setBytes(3, new byte[] { 8, 9 }, 0, 2);

		assertArrayEquals(new byte[] { 1, 2, 3, 8, 9 }, bank.toByteArray());
		assertEquals(5, buffer.size());
		assertEquals(5, bank.size());
	}

}
