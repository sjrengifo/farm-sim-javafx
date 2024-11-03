package org.icesi.integrativetaskii.util;

import org.icesi.integrativetaskii.model.Position;

@FunctionalInterface
public interface IDistance {
    double distance(Position from, Position to);
}
