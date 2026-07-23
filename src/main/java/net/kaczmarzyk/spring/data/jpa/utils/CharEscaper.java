/*
 * Copyright 2014-2026 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package net.kaczmarzyk.spring.data.jpa.utils;

import java.util.*;

/**
 * Component responsible for escaping special characters.
 *
 * @since 3.4
 * @author Sebastian Nawrocki
 */
public class CharEscaper {

    public static final CharEscaper DISABLED = new CharEscaper(null, Set.of());

    private final Character escapeChar;

    private final Set<Character> charsToEscape;

    public CharEscaper(Character escapeChar, Collection<Character> charsToEscape) {
        this.escapeChar = escapeChar;
        this.charsToEscape = Set.copyOf(charsToEscape);
    }

    public String escape(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Character getEscapeChar() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
