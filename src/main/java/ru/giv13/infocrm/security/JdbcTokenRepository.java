package ru.giv13.infocrm.security;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.core.log.LogMessage;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.dao.IncorrectResultSizeDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.web.authentication.rememberme.PersistentRememberMeToken;
import org.springframework.security.web.authentication.rememberme.PersistentTokenRepository;

import javax.sql.DataSource;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;

public class JdbcTokenRepository implements PersistentTokenRepository {
    private final Log logger = LogFactory.getLog(this.getClass());
    private final JdbcTemplate jdbcTemplate;

    public JdbcTokenRepository(DataSource dataSource) {
        jdbcTemplate = new JdbcTemplate(dataSource);
    }

    public void createNewToken(PersistentRememberMeToken token) {
        jdbcTemplate.update("insert into user_remember (series, user_email, token, last_used) values(?, ?, ?, ?)", token.getSeries(), token.getUsername(), token.getTokenValue(), token.getDate());
    }

    public void updateToken(String series, String tokenValue, Date lastUsed) {
        jdbcTemplate.update("update user_remember set token = ?, last_used = ? where series = ?", tokenValue, lastUsed, series);
    }

    public PersistentRememberMeToken getTokenForSeries(String seriesId) {
        try {
            return jdbcTemplate.queryForObject("select series, user_email, token, last_used from user_remember where series = ?", this::createRememberMeToken, seriesId);
        } catch (EmptyResultDataAccessException ex) {
            this.logger.debug(LogMessage.format("Querying token for series '%s' returned no results.", seriesId), ex);
        } catch (IncorrectResultSizeDataAccessException var4) {
            this.logger.error(LogMessage.format("Querying token for series '%s' returned more than one value. Series should be unique", seriesId));
        } catch (DataAccessException ex) {
            this.logger.error("Failed to load token for series " + seriesId, ex);
        }

        return null;
    }

    private PersistentRememberMeToken createRememberMeToken(ResultSet rs, int rowNum) throws SQLException {
        return new PersistentRememberMeToken(rs.getString(2), rs.getString(1), rs.getString(3), rs.getTimestamp(4));
    }

    public void removeUserTokens(String series) {
        jdbcTemplate.update("delete from user_remember where series = ?", series);
    }
}
