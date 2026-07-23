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
package net.kaczmarzyk.spring.data.jpa.domain;

import jakarta.persistence.criteria.*;
import net.kaczmarzyk.spring.data.jpa.utils.CharEscaper;
import net.kaczmarzyk.spring.data.jpa.utils.QueryContext;
import java.util.Arrays;
import java.util.Objects;

/**
 * Filters with {@code path like %pattern%} where-clause.
 *
 * @author Tomasz Kaczmarzyk
 */
public class Like<T> extends PathSpecification<T> implements WithoutTypeConversion, CharEscapeAware {

    private static final long serialVersionUID = 1L;

    protected String argument;

    protected Character escapeChar;

    protected String pattern;

    public Like(QueryContext queryContext, String path, String... args) {
        super(queryContext, path);
        if (args == null || args.length != 1) {
            throw new IllegalArgumentException("Expected exactly one argument (the fragment to match against), but got: " + Arrays.toString(args));
        } else {
            this.argument = args[0];
            applyCharEscaper(CharEscaper.DISABLED);
        }
    }

    protected String resolvePattern(String argument, CharEscaper charEscaper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void applyCharEscaper(CharEscaper charEscaper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Predicate toPredicate(Root<T> root, CriteriaQuery<?> query, CriteriaBuilder builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
